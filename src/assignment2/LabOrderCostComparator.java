package assignment2;

import java.util.Comparator;
import java.util.*;

public class LabOrderCostComparator implements Comparator<LabTest>{
	private List<Billable> database;
	
	public LabOrderCostComparator(List<Billable> database) {
		this.database = database;
	}
	
	@Override
	public int compare(LabTest lt1, LabTest lt2) {
		return Double.compare(calculateTotalCost(lt1),calculateTotalCost(lt2));
	}
	
	public double calculateTotalCost(LabTest lt) {
		double total = 0.0;
		for(Billable b : database) {
			if(b instanceof LabOrder) {
				LabOrder lo = (LabOrder) b;
				if(lo.getLabCode().equals(lt.getTestCode())) {
					double cost = lo.calculateContribution();
					if(lo instanceof MedicareOrder) {
						cost = cost * 0.80;
					}
					total += cost;
				}
			}
			
		}
		return total;
	}

}
