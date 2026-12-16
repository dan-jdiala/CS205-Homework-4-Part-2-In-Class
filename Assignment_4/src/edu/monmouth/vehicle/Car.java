package edu.monmouth.vehicle;

public class Car implements Vehicle, Comparable<Car> {

	private int engineSize;
    private PowerTypes powerSource;

    public Car(PowerTypes powerSource, int engineSize) throws CarException {
            setPowerSource(powerSource);
            setEngineSize(engineSize);
    }

    public int getEngineSize() {
            return this.engineSize;
    }

    public void setEngineSize(int engineSize) throws CarException {
    	
    	if (engineSize < VehicleConstants.MIN_ENGINE_SIZE || engineSize > VehicleConstants.MAX_ENGINE_SIZE) {
    		throw new CarException("Invalid engine size " + engineSize + ": must be between " + VehicleConstants.MIN_ENGINE_SIZE + " and " + VehicleConstants.MAX_ENGINE_SIZE);
        }
    	
    	this.engineSize = engineSize;
    }

    public PowerTypes getPowerSource() {
            return this.powerSource;
    }

    public void setPowerSource(PowerTypes powerSource) {
            this.powerSource = powerSource;
    }

    @Override
    public void go() {
            System.out.println("Going...");
    }

    @Override
    public void stop() {
            System.out.println("Stopping...");
    }

    @Override
    public PowerTypes powerBy() {
            return this.powerSource;
    }
    
    @Override
	public boolean equals(Object otherObject) {
		
		if (otherObject == null) {
			return false;
		}
		
		if (this.getClass() != otherObject.getClass()) {
			return false;
		}
		
		if (this == otherObject) {
			return true;
		}
		
		Car otherCard = (Car) otherObject;
		return this.engineSize == otherCard.engineSize && this.powerSource.equals(otherCard.powerSource);
		
	}
    
    @Override
	public int hashCode() {
		int result = powerSource.hashCode();
		result = 31 * result + engineSize;
		return result;
	}

    @Override
	public int compareTo(Car otherCar) {
		System.out.println("Car compareTo() invoked: " + this + " compared to " + otherCar);

		int result = Integer.compare(this.engineSize, otherCar.engineSize);

		if (result == 0) {
			result = this.powerSource.compareTo(otherCar.powerSource);
		}

		return result;
	}

    @Override
    public String toString() {
            return "Car - Engine Size: " + getEngineSize() + " | Power Source " + getPowerSource();
    }

}
