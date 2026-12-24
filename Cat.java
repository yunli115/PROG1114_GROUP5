public class Cat extends RescueAnimal{
	
	private boolean isIndoorOnly;
	
	public Cat(String animalId,String name, int age, String healthStatus,boolean isVaccinated, boolean isIndoorOnly){
		super(animalId,name,age,healthStatus,isVaccinated);
		this.isIndoorOnly=isIndoorOnly;
	}
	
	public boolean isIndoorOnly(){
		return isIndoorOnly;
	}
	public void setIndoorOnly(boolean indoorOnly){
		isIndoorOnly=indoorOnly;
	}
	
	@Override
	public String checkSuitability(String environment){
		if(isIndoorOnly && environment.equalsIgnoreCase("Landed House")){
			return"Reminder: Indoor only cat.Please ensure windows and doors are close!";
		}
		return"Great fit for "+environment;
	}
	@Override
		public String toString(){
			String type;
			if (isIndoorOnly){
				type="Cat-indoor";
			}else{
			    type="Cat";
			}
			return "["+type+"] "+super.toString();
		}
}
