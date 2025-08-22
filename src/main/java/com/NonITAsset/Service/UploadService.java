package com.NonITAsset.Service;

import com.NonITAsset.DTO.UploadAssetValidationDTO;
import com.NonITAsset.DTO.UploadValidationResponce;

import java.text.ParseException;

public interface UploadService {
    UploadValidationResponce validateAssetData(UploadAssetValidationDTO uploadAssetValidationDTO, int i) throws ParseException;
}
