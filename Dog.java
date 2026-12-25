public class Dog extends RescueAnimal{
	String size;
	
	public Dog(String animalId,String name,int age,String healthStatus,boolean isVaccinated,String size){
		super(animalId,name,age,healthStatus,isVaccinated);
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
