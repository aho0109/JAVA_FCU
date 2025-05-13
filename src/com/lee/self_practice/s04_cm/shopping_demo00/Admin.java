package com.lee.self_practice.s04_cm.shopping_demo00;

class Admin extends AbstractAdmin {
    // 獨有身分別，透過實作介面獲得

    // 不需再寫toString

    // 瀏覽文章
    @Override
    public String browse() {
        return "你是管理者，當然可以" + super.browse();
    }

    // 刪除文章
    void deleteArticle(Article article) {
        article.delete();
    }

    // 帶參建構子，用來初始化
    public Admin(String userName, String email) {
        super(userName, email);
    }


}