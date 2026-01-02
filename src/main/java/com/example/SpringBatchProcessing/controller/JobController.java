package com.example.SpringBatchProcessing.controller;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.batch.autoconfigure.JobLauncherApplicationRunner;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/jobs")
public class JobController {

	@Autowired
	private JobLauncher jobLauncher;
	@Autowired
	private Job job;
	
	@PostMapping("/importCustomer")
	public void importCsvtoDB() {
		
		JobParameters jobParameter = new JobParametersBuilder()
				.addLong("startAt", System.currentTimeMillis()).toJobParameters();
	RestTemplate restTemplate= new RestTemplate();
	
	try {
		jobLauncher.run(job,jobParameter);
	} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
			| InvalidJobParametersException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
}
