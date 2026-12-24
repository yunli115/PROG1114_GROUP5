import java.util.ArrayList;
public class ShelterManager {
	private ArrayList<RescueAnimal>animalList=new ArrayList<>();
	private ArrayList<AdoptionRecord>recordList=new ArrayList<>();
	
    public void addAnimal(RescueAnimal animal){
    	animalList.add(animal);
    }
    public ArrayList<RescueAnimal>getAllAnimals(){
    	return animalList;
    }
    public ArrayList<AdoptionRecord>getAllRecords(){
    	return recordList;
    }
    public AdoptionRecord processAdoption(RescueAnimal animal,String adopterName,String environment){
    	if(animal.isAdopted()==true){
    		return null;
    	}else{
    		animal.setAdopted(true);
    		String newId="R"+(recordList.size()+1);
    		AdoptionRecord newRecord=new AdoptionRecord(newId,adopterName,environment,animal);
    		recordList.add(newRecord);
    		return newRecord;
    	}
    }
    public ArrayList<RescueAnimal>searchAnimals(String keyword,boolean availableOnly){
    	ArrayList<RescueAnimal>result=new ArrayList<>();
    	for(int i=0;i<animalList.size();i++){
    		RescueAnimal a=animalList.get(i);
    		boolean nameMatch=a.getName().toLowerCase().contains(keyword.toLowerCase());
    		if(availableOnly==true){
    			if(nameMatch&&a.isAdopted()==false){
    				result.add(a);
    			}
    		}else{
    			if(nameMatch){
    				result.add(a);
    				}
    			}
    		}
    		return result;
    	}
    	public int getTotalAnimals(){
    		return animalList.size();
    	}
    	public int getAdoptedCount(){
    		int count=0;
    		for(int i=0;i<animalList.size();i++){
    			if(animalList.get(i).isAdopted()==true){
    				count++;
    			}
    		}
    		return count;
    	}
    	public int getAvailableCount(){
    		return getTotalAnimals()-getAdoptedCount();
    	}
    	
    	public int getVaccinatedCount(){
    		int count=0;
    		for(int i=0;i<animalList.size();i++){
    			if(animalList.get(i).isVaccinated()==true){
    				count++;
    			}
    		}
    		return count;
    	}
    }
