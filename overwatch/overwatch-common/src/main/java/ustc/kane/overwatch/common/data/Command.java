package ustc.kane.overwatch.common.data;

import com.alibaba.fastjson.JSON;

import java.util.HashMap;

public class Command {

    private int type;

    private HashMap<String, String> contents;

    /**
     * Getter for property 'type'.
     *
     * @return Value for property 'type'.
     */
    public int getType() {
        return type;
    }

    /**
     * Setter for property 'type'.
     *
     * @param type Value to set for property 'type'.
     */
    public void setType(int type) {
        this.type = type;
    }

    /**
     * Getter for property 'contents'.
     *
     * @return Value for property 'contents'.
     */
    public HashMap<String, String> getContents() {
        return contents;
    }

    /**
     * Setter for property 'contents'.
     *
     * @param contents Value to set for property 'contents'.
     */
    public void setContents(HashMap<String, String> contents) {
        this.contents = contents;
    }

    @Override
    public String toString() {
        return JSON.toJSONString(this) + "\n";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        Command command = (Command) o;

        if (type != command.type)
            return false;
        return contents != null ? contents.equals(command.contents) : command.contents == null;
    }

    @Override
    public int hashCode() {
        int result = type;
        result = 31 * result + (contents != null ? contents.hashCode() : 0);
        return result;
    }
}
