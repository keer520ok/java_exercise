package practice.io;
import java.io.File;

/**
 * 多階層ディレクトリを再帰的に削除する
 * サブフォルダ・配下の全ファイルを含めて完全に削除
 */
public class Ex05 {
    public static void main(String[] args) {
        // 削除対象のディレクトリパスを指定
        String targetPath = "./testDir";
        File targetDir = new File(targetPath);

        // 事前バリデーション
        if (!targetDir.exists()) {
            System.out.println("削除対象のディレクトリが存在しません：" + targetPath);
            return;
        }
        if (!targetDir.isDirectory()) {
            System.out.println("指定されたパスはディレクトリではありません：" + targetPath);
            return;
        }

        boolean result = deleteDirectory(targetDir);
        if (result) {
            System.out.println("ディレクトリの削除が正常に完了しました。");
        } else {
            System.out.println("ディレクトリの削除に失敗しました。権限やファイルロックを確認してください。");
        }
    }

    /**
     * ディレクトリを再帰的に削除する
     * 配下のファイル・サブディレクトリを先に削除し、最後に自身を削除
     *
     * @param dir 削除対象のディレクトリ
     * @return 削除が全て成功した場合true、途中で失敗した場合false
     */
    private static boolean deleteDirectory(File dir) {
        File[] items = dir.listFiles();
        // 権限エラーなどで一覧が取得できない場合は削除失敗と判定
        if (items == null) {
            return false;
        }

        // 配下の全要素を下位から順に削除
        for (File item : items) {
            if (item.isFile()) {
                // ファイルの場合は直接削除
                boolean deleted = item.delete();
                if (!deleted) {
                    System.err.println("削除失敗：" + item.getAbsolutePath());
                    return false;
                }
            } else if (item.isDirectory()) {
                // ディレクトリの場合は再帰的に同じ削除処理を実行
                boolean success = deleteDirectory(item);
                if (!success) {
                    return false;
                }
            }
        }

        // 配下が空になった時点で自身のディレクトリを削除
        return dir.delete();
    }
}
