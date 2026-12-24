public class Dog extends RescueAnimal{
	String size;//(: "Small","Medium","Large");
	
	public Dog(String animalId,String name,int age,String healthStatus,boolean isVaccinated,boolean isAdopted){
		super(animalId,name,age,healthStatus,isVaccinated,isAdopted);
		this.size=size;
	}
	@Override
	public String checkSuitability(String environment){
		return "General suitability confirmed.";
	}
	@Override
	public String toString(){
		return"[Dog - "+size+"] "+super.toString();
	}
}