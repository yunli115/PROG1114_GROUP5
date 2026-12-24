

public class AdoptionRecord {
	private String recordId;
	private String adopterName;
	private String livingEnvironment;
	private RescueAnimal adoptedAnimal;
	
	public AdoptionRecord(String recordId, String adopterName, String livingEnvironment,RescueAnimal adoptedAnimal){
		this.recordId=recordId;
		this.adopterName=adopterName;
		this.livingEnvironment=livingEnvironment;
		this.adoptedAnimal=adoptedAnimal;
	}
	public String getRecordId(){
		return recordId;
	}
	public String getAdopterName(){
		return adopterName;
	}
	public String getLivingEnvironment(){
		return livingEnvironment;
	}
	public RescueAnimal getAdoptedAnimal(){
		return adoptedAnimal;
	}
	@Override
		public String toString(){
			return"Record"+recordId+": "+adopterName+" adopted"+adoptedAnimal.getName()+" ("+livingEnvironment+")");
		}
}
