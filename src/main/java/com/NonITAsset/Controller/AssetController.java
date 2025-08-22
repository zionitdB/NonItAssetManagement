/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.Controller;

import com.NonITAsset.DTO.*;
import com.NonITAsset.Model.*;
import com.NonITAsset.Repo.*;
import com.NonITAsset.Service.UploadService;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Controller
@CrossOrigin(origins = "*")
@RequestMapping("/asset")
public class AssetController {



  public final AssetRepo assetRepo;
  public final LocationRepo locationRepo;
  public final CategoryRepo categoryRepo;
  public final SubCategoryRepo subCategoryRepo;
  public final SiteRepo siteRepo;
  public final UploadService uploadService;
    public AssetController(AssetRepo assetRepo, LocationRepo locationRepo, CategoryRepo categoryRepo, SubCategoryRepo subCategoryRepo, SiteRepo siteRepo, UploadService uploadService) {
        this.assetRepo = assetRepo;
        this.locationRepo = locationRepo;
        this.categoryRepo = categoryRepo;
        this.subCategoryRepo = subCategoryRepo;
        this.siteRepo = siteRepo;
        this.uploadService = uploadService;
    }

    @RequestMapping(value = "/addAsset", method = RequestMethod.POST)
    public @ResponseBody ResponceObject addAsset(@RequestBody AssetDTO assetDTO) {
        ResponceObject responceObject = new ResponceObject();
        try {

         for(String assetCode:assetDTO.getAssetCodes()){


             Asset asset= new Asset();
             asset.setAssetName(assetDTO.getAssetName());
             asset.setAssetCode(assetCode);
             asset.setLocation(assetDTO.getLocation());
             asset.setCategory(assetDTO.getCategory());

             asset.setSubCategory(assetDTO.getSubCategory());
             asset.setAllocationStatus("In-Stock");
             asset.setConditionStatus("OK");
             asset.setDescription(assetDTO.getDescription());
             asset.setPurchaseDate(assetDTO.getPurchaseDate());
             asset.setSite(assetDTO.getSite());
             asset.setWarrantyDate(assetDTO.getWarrantyDate());
             assetRepo.save(asset);

         }
            responceObject.setCode(200);
            responceObject.setMessage("Data Added Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println(e.toString());
            responceObject.setCode(200);
            responceObject.setMessage(e.toString());
        }
        return responceObject;
    }

    @RequestMapping(value = "/checkAssetByAssetCode", method = RequestMethod.GET)
    public @ResponseBody ResponceObject checkAssetByAssetCode(@RequestParam("assetCode") String assetCode) {
        ResponceObject responceObject = new ResponceObject();
        try {
            Optional<Asset> optionalAsset = assetRepo.findByAssetCode(assetCode);
            if(optionalAsset.isPresent()){
                responceObject.setCode(500);
                responceObject.getMessage("Asset Code already Exit");
            }else{
                responceObject.setCode(200);
                responceObject.getMessage("Asset Code Is Valid");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return responceObject;
    }

    @RequestMapping(value = "/getAssetByAssetCode", method = RequestMethod.GET)
    public @ResponseBody ResponceObject getAssetByAssetCode(@RequestParam("assetCode") String assetCode) {
        ResponceObject responceObject = new ResponceObject();
        try {
            Optional<Asset> optionalAsset = assetRepo.findByAssetCode(assetCode);
            if(optionalAsset.isPresent()){
                responceObject.setCode(200);
                responceObject.getMessage("Asset Code is Valid ");
                responceObject.setData(optionalAsset.get());
            }else{
                responceObject.setCode(200);
                responceObject.getMessage("Asset Code Is In-Valid");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return responceObject;
    }

    @RequestMapping(value = "/getAssetByAssetCodeForAllocation", method = RequestMethod.GET)
    public @ResponseBody ResponceObject getAssetByAssetCodeForAllocation(@RequestParam("assetCode") String assetCode) {
        ResponceObject responceObject = new ResponceObject();
        try {
            Optional<Asset> optionalAsset = assetRepo.findByAssetCode(assetCode);
            if(optionalAsset.isPresent()){
                if(optionalAsset.get().getAllocationStatus().equalsIgnoreCase("Allocated")){
                    responceObject.setCode(200);
                    responceObject.getMessage("Asset Code already Alocated");
                }else{
                    responceObject.setCode(200);
                    responceObject.getMessage("Asset Code Valid");
                    responceObject.setData(optionalAsset.get());
                }

            }else{
                responceObject.setCode(200);
                responceObject.getMessage("Asset Code Is In-Valid");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return responceObject;
    }
    @RequestMapping(value = "/getAssetByLimit", method = RequestMethod.GET)
    public @ResponseBody List<Asset> getAssetByLimit(@RequestParam("pageNo") int pageNo,
                                                     @RequestParam("perPage") int perPage) {
        List<Asset> list = new ArrayList<Asset>();
        try {
            list = assetRepo.getPaginationByLimit(Asset.class, pageNo, perPage);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    @RequestMapping(value = "/getAssetDataByGroupSearch", method = RequestMethod.POST)
    public @ResponseBody  List<Asset> getAssetDataByGroupSearch(@RequestBody GroupSearchDTO groupSearchDTO) {

        List<Asset> assets = new ArrayList<Asset>();
        try {

            assets = this.assetRepo.getListByGroupSearch(Asset.class, groupSearchDTO);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return assets;
    }


    @RequestMapping(value = "/getAssetCount", method = RequestMethod.GET)
    public @ResponseBody int getAssetCount() {
        int count = 0;
        try {
            count = (int) assetRepo.count();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    @RequestMapping(value = "/getAssetCountByGroupSearch", method = RequestMethod.POST)
    public @ResponseBody int getAssetCountByGroupSearch(@RequestBody GroupSearchDTO groupSearchDTO) {
        int count = 0;
        try {
            count = assetRepo.getCountByGroupSearch(Employee.class,groupSearchDTO);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    @RequestMapping(value = "/getAllAssetRepo", method = RequestMethod.GET)
    public @ResponseBody List<Asset> getAllAssetRepo() {
        List<Asset> list = new ArrayList<Asset>();
        try {
            list = assetRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @RequestMapping(value = "/getAllLocation", method = RequestMethod.GET)
    public @ResponseBody List<Location> getAllLocation() {
        List<Location> list = new ArrayList<Location>();
        try {
            list = locationRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    @RequestMapping(value = "/getAllSitebyLocation", method = RequestMethod.GET)
    public @ResponseBody List<Site> getAllSitebyLocation(@RequestParam("locationId") int locationId) {
        List<Site> list = new ArrayList<Site>();
        try {
            list = siteRepo.findAllByLocation(locationId);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    @RequestMapping(value = "/getAllSubCategorybyCategory", method = RequestMethod.GET)
    public @ResponseBody List<SubCategory> getAllSubCategorybyCategory(@RequestParam("categoryId") int categoryId) {
        List<SubCategory> list = new ArrayList<SubCategory>();
        try {
            list = subCategoryRepo.findAllCategory(categoryId);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    @RequestMapping(value = "/getAllCategory", method = RequestMethod.GET)
    public @ResponseBody List<Category> getAllCategory() {
        List<Category> list = new ArrayList<Category>();
        try {
            list = categoryRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @PostMapping("/uploadAsset")
    public @ResponseBody UploadReponce uploadAsset(@RequestPart("file") MultipartFile file, @RequestParam("uploadedBy") int uploadedBy) throws ParseException {
        ResponceObject status = new ResponceObject();
        UploadReponce uploadReponce= new UploadReponce();
        List<UploadDTO> list= new ArrayList<>();
        int uploadedCount = 0;
        int totalCount = 0;
        System.out.println("----------------------------------------------------UPLOAD INVENTORY------------------------------------------");
        String responceMsg = "";

        String uploadBy=String.valueOf(uploadedBy);


        try {
            if (file != null &&
                    !file.isEmpty())
                try {
                    File dir = new File(System.getProperty("catalina.base"), "uploads");
                    File uplaodedFile = new File(dir + file.getOriginalFilename());
                    file.transferTo(uplaodedFile);
                    FileInputStream excelFile = new FileInputStream(uplaodedFile);
                    XSSFWorkbook xSSFWorkbook = new XSSFWorkbook(excelFile);
                    FormulaEvaluator evaluator = xSSFWorkbook.getCreationHelper().createFormulaEvaluator();
                    DataFormatter formatter = new DataFormatter();
                    Sheet datatypeSheet = xSSFWorkbook.getSheetAt(0);
                    totalCount = datatypeSheet.getLastRowNum();

                    UploadDetail uploadDetial = new UploadDetail();
                    uploadDetial.setFileUploadDate(new Date());


                    String filename = file.getOriginalFilename();
                    uploadDetial.setFileName(filename);
                    uploadDetial.setModuleName("Asset");
                    uploadDetial.setNoOfData(datatypeSheet.getLastRowNum());
                    uploadDetial.setStatus("Pending");
                    //uploadDetial.set
                    //UploadDetial uploadDetial1 =uploadDetialRepo.save(uploadDetial);
                    int i = 0;
                    int inx=1;
                    System.out.println("SIZE of sheet "+datatypeSheet.getLastRowNum());
                    while (i <= datatypeSheet.getLastRowNum()) {
                        if (totalCount == 0) {
                            uploadReponce.setCode(500);
                            uploadReponce.setMessage("Data Not Found in sheet");
                            String str1 = "";
                            str1 = "Uploading...... ";
                            str1 = str1 + " \r\n  File Name :: " + file.getOriginalFilename();
                            str1 = str1 + " \r\n Upaloading Date :: " + new Date();
                            str1 = str1 + " \r\n Upaload  By:: " + uploadBy;
                            str1 = str1 + " \r\n Uploding row done " + uploadedCount + " out of " + totalCount;
                            str1 = str1 + "\r\n Data Not Found in sheet";
                            String str2 = str1 + " \r\n " + responceMsg;
                            status.setResmessage(str2);
                            uploadReponce.setResponceLog(str2);
                            return uploadReponce;
                        }
                        XSSFRow row = null;
                        row = (XSSFRow)datatypeSheet.getRow(i++);


                        String locationName = formatter.formatCellValue((Cell)row.getCell(1), evaluator);
                        String siteName = formatter.formatCellValue((Cell)row.getCell(2), evaluator);
                        String categoryName = formatter.formatCellValue((Cell)row.getCell(3), evaluator);
                        String subcategoryName = formatter.formatCellValue((Cell)row.getCell(4), evaluator);
                        String assetName = formatter.formatCellValue((Cell)row.getCell(5), evaluator);
                        String assetCode = formatter.formatCellValue((Cell)row.getCell(6), evaluator);
                        String description = formatter.formatCellValue((Cell)row.getCell(7), evaluator);
                        String purchaseDate= formatter.formatCellValue((Cell)row.getCell(8), evaluator);
                        String warrantyDate = formatter.formatCellValue((Cell)row.getCell(9), evaluator);


                        if (i == 1) {


                            if (locationName.equalsIgnoreCase("Location")
                                    && siteName.equalsIgnoreCase("Site")
                                    && categoryName.equalsIgnoreCase("Category")
                                    && subcategoryName.equalsIgnoreCase("Sub Category")
                                    && assetName.equalsIgnoreCase("Asset Name")
                                    && assetCode.equalsIgnoreCase("Asset Code"))
                            {

                                continue;
                            }else {
                                String message="";
                                uploadReponce.setCode(500);


                                if(!locationName.equalsIgnoreCase("Location")){
                                    message+="\n Column  1 Location Name is not Match with default  ";
                                }

                                if(!siteName.equalsIgnoreCase("Site")){
                                    message+="\n  Column  2 Site Name is not Match with default  ";
                                }
                                if(!categoryName.equalsIgnoreCase("Category")){
                                    message+="\n  Column  3 Category Name is not Match with default  ";
                                }
                                if(!subcategoryName.equalsIgnoreCase("Sub Category")){
                                    message+="\n  Column  4 Sub Category Name is not Match with default  ";
                                }


                                if(!assetName.equalsIgnoreCase("Asset Name")){
                                    message+="\n  Column  5 Asset  Name is not Match with default  ";
                                }
                                if(!assetCode.equalsIgnoreCase("Asset Code")){
                                    message+="\n  Column  6 Asset Code  Name is not Match with default  ";
                                }





                                uploadReponce.setMessage("Wrong Sheet Selected. checking......................................... \n "+message);
                                String str2 = "";
                                str2 = "Uploading...... ";
                                str2 = str2 + " \r\n  File Name :: " + file.getOriginalFilename();
                                str2 = str2 + " \r\n Upaloading Date :: " + new Date();
                                str2 = str2 + " \r\n Upaload  By:: " + uploadBy;
                                str2 = str2 + " \r\n Uploding row done " + uploadedCount + " out of " + totalCount;
                                str2 = str2 + "\r\n Wrong Sheet Selected";
                                String str3 = str2 + " \r\n " + responceMsg;
                                uploadReponce.setResponceLog(str3);
                                System.out.println("Status "+status.toString());
                                return uploadReponce;
                            }


                        }
                        else {


                            UploadDTO uploadDTO= new UploadDTO();
                            UploadAssetValidationDTO uploadAssetValidationDTO= new UploadAssetValidationDTO();
                            uploadAssetValidationDTO.setLocationName(locationName);
                            uploadAssetValidationDTO.setSiteName(siteName);
                            uploadAssetValidationDTO.setCategoryName(categoryName);
                            uploadAssetValidationDTO.setSubCategoryName(subcategoryName);
                            uploadAssetValidationDTO.setAssetName(assetName);
                            uploadAssetValidationDTO.setAssetCode(assetCode);
                            uploadAssetValidationDTO.setDescription(description);
                            uploadAssetValidationDTO.setPurchaseDate(purchaseDate);
                            uploadAssetValidationDTO.setWarrantyDate(warrantyDate);

                            UploadValidationResponce uploadAssetValidationResponce=uploadService.validateAssetData(uploadAssetValidationDTO,i);
                            System.out.println("Upload Responce "+uploadAssetValidationResponce.getCode());
                            if(uploadAssetValidationResponce.getCode()==200){
                                uploadedCount++;
                                uploadDTO.setMessage("Data Updated Sucess");
                                Asset assetInventory=uploadAssetValidationResponce.getAsset();

                                assetRepo.save(assetInventory);





                            }else{
                                uploadDTO.setMessage("Data Updated UnSucess");
                                uploadDTO.setData(uploadAssetValidationResponce.getData());
                                uploadDTO.setRowNo(i);
                                uploadDTO.setLogs(uploadAssetValidationResponce.getValidMessages());
                                list.add(uploadDTO);
                            }



                        }

                    }
                    xSSFWorkbook.close();
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
        } catch (IllegalStateException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        uploadReponce.setCode(200);
        uploadReponce.setMessage("Data Uploaded");
        uploadReponce.setUploadDataLogs(list);
        String str2 = "";
        str2 = "Uploading...... ";
        str2 = str2 + " \r\n  File Name :: " + file.getOriginalFilename();
        str2 = str2 + " \r\n Upaloading Date :: " + new Date();
        str2 = str2 + " \r\n Upaload  By:: " + uploadBy;
        str2 = str2 + " \r\n Uploding row done " + uploadedCount + " out of " + totalCount;
        str2 = str2 + "\r\n Uploding Successfully with Follosing Contrians";
        String str3 = str2 + " \r\n " + responceMsg;
        uploadReponce.setResponceLog(str3);

        //return status;
        return uploadReponce;
    }
}
