package com.sidharth.JobApp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sidharth.JobApp.model.JobPost;
import com.sidharth.JobApp.repo.JobRepo;

@Service
public class JobService {
	@Autowired
	public JobRepo repo;
	
	
	
	//method to return all JobPosts
	public List<JobPost> returnAllJobPosts() {
		return repo.returnAllJobPosts();

		
	}
	
	
	
	

	// ***************************************************************************


	
	
	
	// method to add a jobPost
	public void addJobPost1(JobPost jobPost) {
		 repo.addJobPost(jobPost);
	
	}





	public void addJobPost(JobPost jobPost) {
		// TODO Auto-generated method stub
		
	}

	
}