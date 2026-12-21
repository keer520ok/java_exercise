package practice.io;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * ディレクトリ内のファイルを拡張子別に集計する
 * サブディレクトリまで再帰的に走査し、全階層のファイルを対象とする
 */
public class Ex07{
    public static void main(String[] args) {
        // 集計対象のディレクトリパス
        String targetPath = "./testDir";
        File targetDir = new File(targetPath);

        // 事前バリデーション
        if (!targetDir.exists() || !targetDir.isDirectory()) {
            System.out.println("対象のディレクトリが存在しない、またはディレクトリではありません：" + targetPath);
            return;
        }

        // 拡張子別カウント用Map：キー=拡張子（小文字統一）、値=ファイル数
        Map<String, Integer> extensionCount = new HashMap<>();

        // 再帰的に集計実行
        countExtensions(targetDir, extensionCount);

        // 結果出力
        System.out.println("===== 拡張子別ファイル数 =====");
        for (Map.Entry<String, Integer> entry : extensionCount.entrySet()) {
            System.out.printf("%s:%d個%n", entry.getKey(), entry.getValue());
        }
    }

    /**
     * 指定ディレクトリ内のファイルを拡張子別に集計する再帰メソッド
     * @param dir 走査対象のディレクトリ
     * @param countMap 集計結果を格納するMap
     */
    private static void countExtensions(File dir, Map<String, Integer> countMap) {
        File[] files = dir.listFiles();
        // 権限エラーなどでファイル一覧が取得できない場合は該当ディレクトリをスキップ
        if (files == null) {
            return;
        }

        for (File file : files) {
            if (file.isFile()) {
                // ファイルの場合：拡張子を抽出して集計
                String fileName = file.getName();
                int dotIndex = fileName.lastIndexOf(".");

                String ext;
                // 拡張子が正しく存在する場合（先頭のドットは隠しファイル扱いとし、拡張子とみなさない）
                if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
                    // 小文字に統一し、大文字小文字の違いを同一拡張子として扱う
                    ext = fileName.substring(dotIndex + 1).toLowerCase();
                } else {
                    ext = "拡張子なし";
                }

                countMap.put(ext, countMap.getOrDefault(ext, 0) + 1);

            } else if (file.isDirectory()) {
                // ディレクトリの場合：自身を再帰呼び出ししてサブ階層を走査
                countExtensions(file, countMap);
            }
        }
    }
}
