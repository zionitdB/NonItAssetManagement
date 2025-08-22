/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.Service;

import com.NonITAsset.DTO.UploadAssetValidationDTO;
import com.NonITAsset.DTO.UploadValidationResponce;
import com.NonITAsset.Model.*;
import com.NonITAsset.Repo.*;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
@Service
public class UploadServiceImpl implements  UploadService{

    public final LocationRepo locationRepo;
    public final CategoryRepo categoryRepo;
    public final SubCategoryRepo subCategoryRepo;
    public final SiteRepo siteRepo;
    public final AssetRepo assetRepo;
    public UploadServiceImpl(LocationRepo locationRepo, CategoryRepo categoryRepo, SubCategoryRepo subCategoryRepo, SiteRepo siteRepo, AssetRepo assetRepo) {
        this.locationRepo = locationRepo;
        this.categoryRepo = categoryRepo;
        this.subCategoryRepo = subCategoryRepo;
        this.siteRepo = siteRepo;
        this.assetRepo = assetRepo;
    }

    @Override
    public UploadValidationResponce validateAssetData(UploadAssetValidationDTO uploadAssetValidationDTO, int rowNo) throws ParseException {
        UploadValidationResponce uploadAssetValidationResponce = new UploadValidationResponce();
        boolean validData=true;
        int srno=1;
        List<String> validMessages= new ArrayList<String>();
        Location location = null;
        Site site= null;
        Category category= null;
        SubCategory subCategory = null;
        String assetName= null;
        String assetType= null;
        String inventoryStatus= null;
        String govtStatus= null;
        String assetCode= null;
        String assetTagId= null;
        Date purchaseDate= parseDate(uploadAssetValidationDTO.getPurchaseDate());
        Date warrantyDate= parseDate(uploadAssetValidationDTO.getWarrantyDate());


        String locationName = uploadAssetValidationDTO.getLocationName();
        if (uploadAssetValidationDTO.getLocationName()!=null&&!uploadAssetValidationDTO.getLocationName().trim().isEmpty()){
            Optional<Location> locationOptional=locationRepo.findByLocationName(uploadAssetValidationDTO.getLocationName());
            if (locationOptional.isPresent()){
                location=locationOptional.get();
            }else {
                Location locationNew= new Location();
                locationNew.setLocationName(uploadAssetValidationDTO.getLocationName());
                location=locationRepo.save(locationNew);
               /* validData=false;
                String message=srno+" .  Invalid Location Name is  For Row No : "+rowNo;
                validMessages.add(message);srno++;*/
            }
        }else{
            validData=false;
            String message=srno+" .  Location Name is Not Available For Row No : "+rowNo;
            validMessages.add(message);srno++;
        }



        if (uploadAssetValidationDTO.getSiteName()!=null&&!uploadAssetValidationDTO.getSiteName().trim().isEmpty()){
            Optional<Site> siteOptional=siteRepo.findBySiteName(uploadAssetValidationDTO.getSiteName());
            if(siteOptional.isPresent()){
                site=siteOptional.get();
            }else{
                Site siteNew = new Site();
                siteNew.setSiteName(uploadAssetValidationDTO.getSiteName());
                site=siteRepo.save(siteNew);
               /* validData=false;
                String message=srno+" .  Invalid Site Name is  For Row No : "+rowNo;
                validMessages.add(message);srno++;*/
            }
        }else {
            validData=false;
            String message=srno+" .  Site Name is Not Available For Row No : "+rowNo;
            validMessages.add(message);srno++;
        }


        if (uploadAssetValidationDTO.getCategoryName()!=null&&!uploadAssetValidationDTO.getCategoryName().trim().isEmpty()){
            Optional<Category> categoryOptional=categoryRepo.findByName(uploadAssetValidationDTO.getCategoryName());
            if(categoryOptional.isPresent()){
                category=categoryOptional.get();
            }else{
                validData=false;
                String message=srno+" .  Invalid Category Name is  For Row No : "+rowNo;
                validMessages.add(message);srno++;
            }
        }else {
            validData=false;
            String message=srno+" . Category Name is Not Available For Row No : "+rowNo;
            validMessages.add(message);srno++;
        }

        if (uploadAssetValidationDTO.getSubCategoryName()!=null&&!uploadAssetValidationDTO.getSubCategoryName().trim().isEmpty()){
            Optional<SubCategory> subCategoryOptional=subCategoryRepo.findBySubCategoryName(uploadAssetValidationDTO.getSubCategoryName());
            if(subCategoryOptional.isPresent()){
                subCategory=subCategoryOptional.get();
            }else{
                validData=false;
                String message=srno+" .  Invalid Category Name is  For Row No : "+rowNo;
                validMessages.add(message);srno++;
            }
        }else {
            validData=false;
            String message=srno+" . Category Name is Not Available For Row No : "+rowNo;
            validMessages.add(message);srno++;
        }




        if (uploadAssetValidationDTO.getAssetCode()!=null&&!uploadAssetValidationDTO.getAssetCode().trim().isEmpty()){
            Optional<Asset>  assetInventoryOptional=assetRepo.findByAssetCode(uploadAssetValidationDTO.getAssetCode());
            if(assetInventoryOptional.isPresent()){
                validData=false;
                String message=srno+" . Asset Code Already Exist For Row No : "+rowNo;
                validMessages.add(message);srno++;
            }else{
                assetCode=uploadAssetValidationDTO.getAssetCode();
            }
        }else{
            validData=false;
            String message=srno+" . Serial No   is Not Available For Row No : "+rowNo;
            validMessages.add(message);srno++;
        }

        if (uploadAssetValidationDTO.getAssetName()!=null&&!uploadAssetValidationDTO.getAssetName().trim().isEmpty()){
            assetName=uploadAssetValidationDTO.getAssetName();
        }else{
            validData=false;
            String message=srno+" . Serial No   is Not Available For Row No : "+rowNo;
            validMessages.add(message);srno++;
        }


        if(validData){
            Asset assetInventory= new Asset();
            assetInventory.setLocation(location);
            assetInventory.setSite(site);
            assetInventory.setCategory(category);
            assetInventory.setAssetCode(assetCode);
            assetInventory.setSubCategory(subCategory);
            assetInventory.setConditionStatus("Ok");
            assetInventory.setAssetName(assetName);
            assetInventory.setWarrantyDate(warrantyDate);
            assetInventory.setAllocationStatus("In-Stock");
            assetInventory.setDescription(uploadAssetValidationDTO.getDescription());
            assetInventory.setPurchaseDate(purchaseDate);
          //  assetInventory.setMaxNo();
            uploadAssetValidationResponce.setCode(200);
            uploadAssetValidationResponce.setMessage("Valid Data");
            System.out.println("Datta PREP :: "+assetInventory.toString());
            uploadAssetValidationResponce.setAsset(assetInventory);

        }else{
            uploadAssetValidationResponce.setCode(500);
            uploadAssetValidationResponce.setMessage("InValid Data");
            uploadAssetValidationResponce.setData(uploadAssetValidationDTO);

        }
        uploadAssetValidationResponce.setValidMessages(validMessages);
        uploadAssetValidationResponce.setRow(rowNo);
        return  uploadAssetValidationResponce;

    }
    private Date parseDate(String dateStr) throws ParseException {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }

        String trimmedDate = dateStr.trim();
        SimpleDateFormat dateFormatter;
        System.out.println("PARSE DATE "+trimmedDate);
        if (trimmedDate.contains("/")) {
            dateFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
        } else {
            dateFormatter = new SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH);
        }

        return dateFormatter.parse(trimmedDate);
    }

}
