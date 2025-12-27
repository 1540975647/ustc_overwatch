package ustc.kane.overwatch.agent.utils;

import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.Random;

public class Utils {
    
    /**
     * 生成随机名称
     * @return
     */
    public static String genRandomName() {
        int maxNum = 255;
        int i;
        int count = 0;
        char[] str = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K',
                'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W',
                'X', 'Y', 'Z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        StringBuilder pwd = new StringBuilder("");
        Random r = new Random();
        while (count < 8) {
            i = Math.abs(r.nextInt(maxNum));
            if (i >= 0 && i < str.length) {
                pwd.append(str[i]);
                count++;
            }
        }
        return pwd.toString();
    }
    
    /**
     * 获取CPU核心数
     * @return
     */
    public static int getCpuNum() {
        OperatingSystemMXBean osmxb = (OperatingSystemMXBean) ManagementFactory
                .getOperatingSystemMXBean();
        return osmxb.getAvailableProcessors();
    }
    
    
    /**
     * 获取操作系统信息
     * @return
     */
    public static String getOs() {
        OperatingSystemMXBean osmxb = (OperatingSystemMXBean) ManagementFactory
                .getOperatingSystemMXBean();
        return osmxb.getArch() + osmxb.getName() + osmxb.getVersion();
    }
    
    /**
     * 获取系统平均负载
     * @return
     */
    public static double getAvgLoad() {
        OperatingSystemMXBean osmxb = ManagementFactory.getOperatingSystemMXBean();
        double load = osmxb.getSystemLoadAverage();
        
        // If system load average is not available (e.g., Windows returns -1),
        // try to use proprietary com.sun.management.OperatingSystemMXBean to get CPU load.
        if (load < 0) {
            if (osmxb instanceof com.sun.management.OperatingSystemMXBean) {
                com.sun.management.OperatingSystemMXBean sunOsmxb = (com.sun.management.OperatingSystemMXBean) osmxb;
                double systemCpuLoad = sunOsmxb.getSystemCpuLoad();
                
                // systemCpuLoad is between 0.0 and 1.0. 
                // To make it comparable to "load average" (which scales with core count),
                // we multiply by the number of processors.
                // If systemCpuLoad is < 0 (not available), we return -1 or 0.
                if (systemCpuLoad >= 0) {
                    return systemCpuLoad * osmxb.getAvailableProcessors();
                }
            }
        }
        return load;
    }
}
