package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface.backend_demo00_member_v2;

interface Accountable {
    int testThis = 25;
    String str = "KAKERU";

    // 覆寫toString，改成顯示身分資訊
    // 後續子類不需再覆寫，但子類使用的話仍是【多型】的體現
    @Override
    public String toString();

    default void printIsAdmin() {
        System.out.println(this.str);
    }

    // 瀏覽
    // 全員皆可瀏覽，但依據權限別有不同提示
    // 後續子類以【覆寫】aka【多型】實現browse()方法
    // GPT建議public
    default String browse() {
        return "瀏覽頁面";
    }


}
