import java.util.ArrayList;
import java.util.List;

// PPT页面管理类
public class PPTManager {
    private static PPTManager instance;
    private List<PPTPage> pages; // 所有页面集合
    private int currentPageIndex; // 当前选中页索引

    private PPTManager() {
        pages = new ArrayList<>();
        // 默认创建1个空白页
        addNewPage();
        currentPageIndex = 0;
    }

    public static PPTManager getInstance() {
        if (instance == null) {
            instance = new PPTManager();
        }
        return instance;
    }

    // 添加新页面
    public void addNewPage() {
        // 页面尺寸设为标准PPT尺寸（宽1024，高768）
        pages.add(new PPTPage(1024, 768));
    }

    // 获取当前页面
    public PPTPage getCurrentPage() {
        return pages.get(currentPageIndex);
    }

    // 切换到指定页面
    public void setCurrentPageIndex(int index) {
        if (index >= 0 && index < pages.size()) {
            currentPageIndex = index;
        }
    }

    // 获取所有页面
    public List<PPTPage> getAllPages() {
        return new ArrayList<>(pages); // 返回副本，避免外部修改
    }

    // 获取当前页索引
    public int getCurrentPageIndex() {
        return currentPageIndex;
    }

    // 删除当前页（至少保留1页）
    public void removeCurrentPage() {
        if (pages.size() > 1) {
            pages.remove(currentPageIndex);
            currentPageIndex = Math.min(currentPageIndex, pages.size() - 1);
        }
    }
}