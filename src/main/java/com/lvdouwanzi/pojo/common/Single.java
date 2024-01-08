package com.lvdouwanzi.pojo.common;

public class Single {



    private Single() {
        // 私有构造方法 禁止外部实例化
    }

    private static class SingleEg {
        private static final Single SINGLE_EG = new Single();
    }

    public static Single getInstance2() {
        return SingleEg.SINGLE_EG;
    }


    static Single single;

    public static Single getInstance() {
        if (single == null) {
            synchronized (Single.class) {
                if (single == null) {
                    single = new Single();
                }
            }
        }

        return single;
    }
}
