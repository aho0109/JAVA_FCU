package com.lee.self_practice.s01_object_basic.b03_extends.backend_demo01;

class Guest extends AbstractAccount implements Accountable {
    public Guest() {}

    // 不需再寫toString

    // 瀏覽文章
    @Override
    public String browse() {
        return "可憐，只能" + super.browse();
    }

}

