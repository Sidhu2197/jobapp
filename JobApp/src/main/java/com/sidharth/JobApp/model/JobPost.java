package com.sidharth.JobApp.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobPost {
    public JobPost(int i, String string, String string2, int j, List<String> of) {
		// TODO Auto-generated constructor stub
	}
	private int postId;
    private String postProfile;
    private String postDesc;
    private int reqExperience;
    private List<String> postTechStack;
}