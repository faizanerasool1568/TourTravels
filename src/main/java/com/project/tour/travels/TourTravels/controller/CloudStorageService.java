package com.project.tour.travels.TourTravels.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;

@Service
public class CloudStorageService {

	@Value("${gcp.bucket-name}")
	private String bucketName;
	@Value("${gcp.uploadpath}")
	private String uploadPath;
	@Value("${gcp.downloadpath}")
	private String downlaodPath;
	private final Storage storage = StorageOptions.getDefaultInstance().getService();
	private static final Logger logger = LoggerFactory.getLogger(CloudStorageService.class);

	// Upload
	public String uploadFile(MultipartFile file, String fileName) throws IOException {
		String filePath = uploadPath + fileName;
		logger.info("New Filename with path : {}", filePath);

		BlobId blobId = BlobId.of(bucketName, fileName);

		BlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType(file.getContentType()).build();

		storage.create(blobInfo, file.getBytes());

		return filePath.replaceAll("^.*[\\/\\\\]", "");

	}

	// View / Download
	public Blob getFile(String fileName) {

		Blob blob = storage.get(bucketName, fileName);

		if (blob == null || !blob.exists()) {
			throw new RuntimeException("File not found");
		}

		return blob;
	}

	// Delete
	public boolean deleteFile(String fileName) {

		return storage.delete(bucketName, fileName);
	}
}
