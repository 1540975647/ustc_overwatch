
package ustc.kane.overwatch.common.data;

public class Report extends Data {
    private String name;
    private String OS;
    private double load;
    private int cpus;

    /**
     * Getter for property 'OS'.
     *
     * @return Value for property 'OS'.
     */
    public String getOS() {
        return OS;
    }

    /**
     * Setter for property 'OS'.
     *
     * @param OS Value to set for property 'OS'.
     */
    public void setOS(String OS) {
        this.OS = OS;
    }

    /**
     * Getter for property 'load'.
     *
     * @return Value for property 'load'.
     */
    public double getLoad() {
        return load;
    }

    /**
     * Setter for property 'load'.
     *
     * @param load Value to set for property 'load'.
     */
    public void setLoad(double load) {
        this.load = load;
    }

    /**
     * Getter for property 'cpus'.
     *
     * @return Value for property 'cpus'.
     */
    public int getCpus() {
        return cpus;
    }

    /**
     * Setter for property 'cpus'.
     *
     * @param cpus Value to set for property 'cpus'.
     */
    public void setCpus(int cpus) {
        this.cpus = cpus;
    }

    /**
     * Getter for property 'name'.
     *
     * @return Value for property 'name'.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for property 'name'.
     *
     * @param name Value to set for property 'name'.
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        Report report = (Report) o;

        if (Double.compare(report.load, load) != 0)
            return false;
        if (cpus != report.cpus)
            return false;
        if (name != null ? !name.equals(report.name) : report.name != null)
            return false;
        return OS != null ? OS.equals(report.OS) : report.OS == null;
    }

    @Override
    public int hashCode() {
        int result;
        long temp;
        result = name != null ? name.hashCode() : 0;
        result = 31 * result + (OS != null ? OS.hashCode() : 0);
        temp = Double.doubleToLongBits(load);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        result = 31 * result + cpus;
        return result;
    }
}
