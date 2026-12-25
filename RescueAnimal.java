public class RescueAnimal{
	private String animalId;
	private String name;
	private int age;
	private String healthStatus;
	private boolean isVaccinated;
	private boolean isAdopted = false;
	
	public RescueAnimal(String animalId,String name,int age,String healthStatus,boolean isVaccinated){
		this.animalId = animalId;
		this.name=name;
		this.age=age;
		this.healthStatus=healthStatus;
		this.isVaccinated=isVaccinated;
		this.isAdopted=false;
	}
	public String getAnimalId(){
		return animalId;
	}
	public String getName(){
		return name;
	}
	public int getAge(){
		return age;
	}
	public String getHealthStatus(){
		return healthStatus;
	}
	public boolean getVaccinated(){
		return isVaccinated;
	}
	public void setVaccinated(boolean isVaccinated){
		this.isVaccinated=isVaccinated;
	}
	public boolean isAdopted(){
		return isAdopted;
	}
	public void setAdopted(boolean isAdopted){
		this.isAdopted=isAdopted;
	}
	public String checkSuitability(String environment){
		return "General suitability confirmed.";
	}
	@Override
	public String toString(){
		return animalId+" | "+name+" ("+age+" years old) - "+(isAdopted ? "Adopted" : "Available");
	}
}
