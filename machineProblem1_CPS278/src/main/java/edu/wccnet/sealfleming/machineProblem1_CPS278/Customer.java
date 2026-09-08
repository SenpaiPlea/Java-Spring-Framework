package edu.wccnet.sealfleming.machineProblem1_CPS278;


// Customer class should have attributes: name and address
public class Customer {
	private String _name = "";
	private Address _address;
	
    public Customer(String name, Address address) {
        this._name = name;
        this._address = address;
    }

    @Override
    public String toString() {
        return "Customer [name= " + _name + ", " + _address + "]";
    }
	
	
	
}
