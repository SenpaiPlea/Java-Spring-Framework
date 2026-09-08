package edu.wccnet.sealfleming.machineProblem1_CPS278;


// Address class
	/*
	 * please enter your address: please enter the street: 1234 Street please enter
	 * city: Ann Arbor please enter state: MI please enter zip code: 48105
	 */
public class Address {
	private String _streetAddress;
	private String _city;
	private String _state;
	private String _zip;
	
	public String get_streetAddress() {
		return _streetAddress;
	}
	public void set_streetAddress(String streetAddress) {
		this._streetAddress = streetAddress;
	}
	public String get_city() {
		return _city;
	}
	public void set_city(String city) {
		this._city = city;
	}
	public String get_state() {
		return _state;
	}
	public void set_state(String state) {
		this._state = state;
	}
	public String get_zip() {
		return _zip;
	}
	public void set_zip(String zip) {
		this._zip = zip;
	}
	
	@Override
	public String toString() {
		return "Address [street Address= " + _streetAddress + 
				", city= " + _city + 
				", state= " + _state + ", zip= "
				+ _zip + "]";
	}
	
	
//	static String [] assembleAddress(String streetAddress, String city, String state, String zip) {
//		String[] fullAddress = {streetAddress, city, state, zip};
//		return fullAddress;
	
	
	
	
	};