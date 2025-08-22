/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.Controller;

import com.NonITAsset.DTO.*;
import com.NonITAsset.Model.*;
import com.NonITAsset.Repo.*;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
@CrossOrigin(origins = "*")
@RequestMapping("/allocation")
public class AllocationController {


    private final AssetAllocationRepo assetAllocationRepo;
    private final AssetAllocationHistoryRepo assetAllocationHistoryRepo;
    public final TransferHistoryRepo transferHistoryRepo;
    public final AssetRepo assetRepo;
    public final EmployeeRepo employeeRepo;
    public final DeskRepo deskRepo;
    public final DepartmentRepo departmentRepo;
    public final ProjectRepo projectRepo;
    public final RoomRepo roomRepo;
    public AllocationController(AssetAllocationRepo assetAllocationRepo, AssetAllocationHistoryRepo assetAllocationHistoryRepo, TransferHistoryRepo transferHistoryRepo, AssetRepo assetRepo, EmployeeRepo employeeRepo, DeskRepo deskRepo, com.NonITAsset.Repo.DepartmentRepo departmentRepo, ProjectRepo projectRepo, RoomRepo roomRepo) {
        this.assetAllocationRepo = assetAllocationRepo;
        this.assetAllocationHistoryRepo = assetAllocationHistoryRepo;
        this.transferHistoryRepo = transferHistoryRepo;
        this.assetRepo = assetRepo;
        this.employeeRepo = employeeRepo;
        this.deskRepo = deskRepo;
        this.departmentRepo = departmentRepo;
        this.projectRepo = projectRepo;
        this.roomRepo = roomRepo;
    }

    @RequestMapping(value = "/transferLocation", method = RequestMethod.POST)
    public @ResponseBody ResponceObject transferLocation(@RequestBody TansferAssetDTO tansferAssetDTO) {
        ResponceObject responceObject = new ResponceObject();
        try {
            AssetAllocation assetAllocation= new AssetAllocation();
            TransferHistory transferHistory= new TransferHistory();
            Asset asset=transferHistory.getAsset();
            asset.setLocation(tansferAssetDTO.getNewlocation());

            transferHistory.setTransferBy(tansferAssetDTO.getTransferBy());
            transferHistory.setAsset(asset);
            transferHistory.setTransferDate(new Date());
            transferHistory.setFromlocation(asset.getLocation());
            transferHistory.setTolocation(tansferAssetDTO.getNewlocation());
            assetRepo.save(asset);
            transferHistoryRepo.save(transferHistory);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println(e.toString());
        }
        return responceObject;
    }

    @RequestMapping(value = "/statusChange", method = RequestMethod.POST)
    public @ResponseBody ResponceObject statusChange(@RequestBody AssetStatusChange assetStatusChange) {
        ResponceObject responceObject = new ResponceObject();
        try {
            Asset asset=assetStatusChange.getAsset();
            asset.setConditionStatus(assetStatusChange.getNewConditionStatus());


            assetRepo.save(asset);


        } catch (Exception e) {
            e.printStackTrace();
            System.err.println(e.toString());
        }
        return responceObject;
    }

    @RequestMapping(value = "/addAllocation", method = RequestMethod.POST)
    public @ResponseBody ResponceObject addAllocation(@RequestBody AllocationDTO allocationDTO) {
        ResponceObject responceObject = new ResponceObject();
        try {
            AssetAllocation assetAllocation= new AssetAllocation();
            AssetAllocationHistory assetAllocationHistory= new AssetAllocationHistory();
            assetAllocation.setAsset(allocationDTO.getAsset());
            assetAllocation.setAllocationBy(allocationDTO.getAllocationBy());
            assetAllocation.setAllocationDate(new Date());

            assetAllocationHistory.setAsset(allocationDTO.getAsset());
            assetAllocationHistory.setAllocationBy(allocationDTO.getAllocationBy());
            assetAllocationHistory.setAllocationDate(new Date());

            if(assetAllocation.getAllocationTo().equalsIgnoreCase("Employee")){
                assetAllocation.setEmployee(allocationDTO.getEmployee());
                assetAllocationHistory.setEmployee(allocationDTO.getEmployee());
            } else if (assetAllocation.getAllocationTo().equalsIgnoreCase("Desk")) {
                assetAllocation.setDesk(allocationDTO.getDesk());
                assetAllocationHistory.setDesk(allocationDTO.getDesk());
            } else if (assetAllocation.getAllocationTo().equalsIgnoreCase("Department")) {
                assetAllocation.setDepartment(allocationDTO.getDepartment());
                assetAllocationHistory.setDepartment(allocationDTO.getDepartment());
            }else if (assetAllocation.getAllocationTo().equalsIgnoreCase("Project")) {
                assetAllocation.setProject(allocationDTO.getProject());
                assetAllocationHistory.setProject(allocationDTO.getProject());
            }else if (assetAllocation.getAllocationTo().equalsIgnoreCase("Room")) {
                assetAllocation.setRoom(allocationDTO.getRoom());
                assetAllocationHistory.setRoom(allocationDTO.getRoom());
            }
            Asset asset=assetAllocation.getAsset();
            asset.setAllocationStatus("Allocated");
            assetRepo.save(asset);
            assetAllocationRepo.save(assetAllocation);
            assetAllocationHistoryRepo.save(assetAllocationHistory);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println(e.toString());
        }
        return responceObject;
    }


    @RequestMapping(value = "/getAssetAllocationByLimit", method = RequestMethod.GET)
    public @ResponseBody List<AssetAllocation> getAssetAllocationByLimit(@RequestParam("pageNo") int pageNo,
                                                     @RequestParam("perPage") int perPage) {
        List<AssetAllocation> list = new ArrayList<AssetAllocation>();
        try {
            list = assetAllocationRepo.getPaginationByLimit(AssetAllocation.class, pageNo, perPage);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    @RequestMapping(value = "/getAssetAllocationDataByGroupSearch", method = RequestMethod.POST)
    public @ResponseBody  List<AssetAllocation> getAssetAllocationDataByGroupSearch(@RequestBody GroupSearchDTO groupSearchDTO) {

        List<AssetAllocation> assets = new ArrayList<AssetAllocation>();
        try {

            assets = this.assetAllocationRepo.getListByGroupSearch(AssetAllocation.class, groupSearchDTO);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return assets;
    }


    @RequestMapping(value = "/getAssetAllocationCount", method = RequestMethod.GET)
    public @ResponseBody int getAssetAllocationCount() {
        int count = 0;
        try {
            count = (int) assetAllocationRepo.count();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    @RequestMapping(value = "/getAssetAllocationCountByGroupSearch", method = RequestMethod.POST)
    public @ResponseBody int getAssetAllocationCountByGroupSearch(@RequestBody GroupSearchDTO groupSearchDTO) {
        int count = 0;
        try {
            count = assetAllocationRepo.getCountByGroupSearch(AssetAllocation.class,groupSearchDTO);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    @RequestMapping(value = "/getAllAssetAllocation", method = RequestMethod.GET)
    public @ResponseBody List<AssetAllocation> getAllAssetAllocation() {
        List<AssetAllocation> list = new ArrayList<AssetAllocation>();
        try {
            list = assetAllocationRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @RequestMapping(value = "/getAllAllocationByAssetCode", method = RequestMethod.GET)
    public @ResponseBody List<AssetAllocation> getAllAllocationByAssetCode(@RequestParam("assetCode") String assetCode) {
        List<AssetAllocation> list = new ArrayList<AssetAllocation>();
        try {
            list = assetAllocationRepo.getAllAllocationHistoryByAssetCode(assetCode);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @RequestMapping(value = "/getAllAllocationHistoryByAssetCode", method = RequestMethod.GET)
    public @ResponseBody List<AssetAllocationHistory> getAllAllocationHistoryByAssetCode(@RequestParam("assetCode") String assetCode) {
        List<AssetAllocationHistory> list = new ArrayList<AssetAllocationHistory>();
        try {
            list = assetAllocationHistoryRepo.getAllAllocationHistoryByAssetCode(assetCode);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }




    @RequestMapping(value = "/getAllProject", method = RequestMethod.GET)
    public @ResponseBody List<Project> getAllProject() {
        List<Project> list = new ArrayList<Project>();
        try {
            list = projectRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    @RequestMapping(value = "/getAllDesk", method = RequestMethod.GET)
    public @ResponseBody List<Desk> getAllDesk() {
        List<Desk> list = new ArrayList<Desk>();
        try {
            list = deskRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    @RequestMapping(value = "/getAllDepartment", method = RequestMethod.GET)
    public @ResponseBody List<Department> getAllDepartment() {
        List<Department> list = new ArrayList<Department>();
        try {
            list = departmentRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    @RequestMapping(value = "/getAllRoom", method = RequestMethod.GET)
    public @ResponseBody List<Room> getAllRoom() {
        List<Room> list = new ArrayList<Room>();
        try {
            list = roomRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    @RequestMapping(value = "/getAllEmployee", method = RequestMethod.GET)
    public @ResponseBody List<Employee> getAllEmployee() {
        List<Employee> list = new ArrayList<Employee>();
        try {
            list = employeeRepo.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
