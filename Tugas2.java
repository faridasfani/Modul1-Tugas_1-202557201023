package tugas2;
public class Tugas2 {
    public static void main(String[] args) {
        String data[][] = {
            {"NAMA:", "NO_HP:", "\tALAMAT:"},
            {"ABDUL", "085646668991", "Kediri"},
            {"KUSNO", "085646668992", "Trenggalek"},
            {"PONIRAN", "085646668999", "Bojonegoro"}
        };

        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[a].length; b++) {
                System.out.print(data[a][b] + "\t\t");
            }
            System.out.println();
        }
    }
}
