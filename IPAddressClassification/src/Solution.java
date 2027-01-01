import java.util.ArrayList;
import java.util.List;

public class Solution {

    public static List<Integer> getRegions(List<String> ip_addresses) {
        List<Integer> results = new ArrayList<>();

        if (ip_addresses == null || ip_addresses.size() <= 1) {
            return results;
        }

        for (int i = 1; i < ip_addresses.size(); i++) {

            String[] octets = ip_addresses.get(i).split("\\.", -1);

            if (octets.length != 4) {
                results.add(-1);
                continue;
            }

            int firstOctet;

            try {
                for (String octet : octets) {
                    int value = Integer.parseInt(octet);

                    if (value < 0 || value > 255) {
                        throw new NumberFormatException();
                    }
                }

                firstOctet = Integer.parseInt(octets[0]);

            } catch (NumberFormatException e) {
                results.add(-1);
                continue;
            }

            if (firstOctet == 0) {
                results.add(-1);
            } else if (firstOctet <= 127) {
                results.add(1);
            } else if (firstOctet <= 191) {
                results.add(2);
            } else if (firstOctet <= 223) {
                results.add(3);
            } else {
                results.add(4);
            }
        }

        return results;
    }
}
