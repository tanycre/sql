package com.kuaishou.sql;

import com.kuaishou.infra.boot.KsSpringApplication;
import com.kuaishou.infra.boot.autoconfigure.KsBootApplication;

@KsBootApplication(scanBasePackages = "com.kuaishou.sql")
public class SqlGeneratorApplication {

    public static void main(String[] args) {
        KsSpringApplication.justRun(args);
    }

}
