package practice.io;

import java.io.File;

/**
 * ディレクトリ内の総ファイルサイズを再帰的に集計する
 * サブフォルダ配下の全ファイルを対象に合計サイズを算出
 */
public class Ex06 {
    public static void main(String[] args) {
        String targetPath = "./testDir";
        File targetDir = new File(targetPath);

        // 事前バリデーション
        if (!targetDir.exists()) {
            System.out.println("指定されたパスが存在しません：" + targetPath);
            return;
        }
        if (!targetDir.isDirectory()) {
            System.out.println("指定されたパスはディレクトリではありません：" + targetPath);
            return;
        }

        long totalBytes = calculateTotalSize(targetDir);

        // 各単位で表示
        System.out.println("===== フォルダ総サイズ =====");
        System.out.printf("合計：%,d バイト%n", totalBytes);
        System.out.printf("合計：%,.2f KB%n", totalBytes / 1024.0);
        System.out.printf("合計：%,.2f MB%n", totalBytes / 1024.0 / 1024.0);
    }

    /**
     * ディレクトリ内の全ファイルサイズを再帰的に集計する
     *
     * @param dir 集計対象のディレクトリ
     * @return 総サイズ（バイト単位）
     */
    private static long calculateTotalSize(File dir) {
        long total = 0;
        File[] items = dir.listFiles();

        // 権限エラーなどで一覧取得できない場合は0として返す
        if (items == null) {
            return 0;
        }

        for (File item : items) {
            if (item.isFile()) {
                // ファイルの場合：サイズを合計に加算
                total += item.length();
            } else if (item.isDirectory()) {
                // ディレクトリの場合：再帰的に配下のサイズを加算
                total += calculateTotalSize(item);
            }
        }
        return total;
    }
}
