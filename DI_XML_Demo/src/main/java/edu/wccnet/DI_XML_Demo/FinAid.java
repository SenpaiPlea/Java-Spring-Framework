package edu.wccnet.DI_XML_Demo;

public class FinAid {
	private College college;
	private FinAidService finAidService;
	public FinAid(College college, FinAidService finAidService) {
		super();
		this.college = college;
		this.finAidService = finAidService;
	}
	
	public void displayFinAid() {
		System.out.println("You received " + finAidService.getFinAidType() + " from " + college.getCollegeName());
	}
	
	
}
