package com.jobportal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.jobportal.dto.CandidateReq;
import com.jobportal.dto.RecruiterReq;
import com.jobportal.service.CandidateService;

@SpringBootTest
class JobPortalApplicationTests {
	
	@Autowired
	private CandidateService candidateService;

	@Test
	void contextLoads() {
	}
	
//	@Test
//	void crateCandiate() {
//	CandidateReq r=new CandidateReq("user", "user@gmail.com", "123", 3, "Developer", "Rohtak");
//	candidateService.registerCandidate(r);
//	System.out.println("create canditate succesfully");
//}
//	
//	@Test
//	void crateRecruiter() {
//	RecruiterReq r=new RecruiterReq("boss", "job portal", "boss@gmail.com", "123");
//	candidateService.registerRecruiter(r);
//	System.out.println("create requiter succesfully");
//}

}
