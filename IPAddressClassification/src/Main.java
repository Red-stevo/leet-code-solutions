import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    List<String> testSet = List.of(new String[]{"4", "192.168.0.1", "198.345.2.1", "10.10.10.10", "234.102.1.4"});

    System.out.println(Solution.getRegions(testSet));
}
