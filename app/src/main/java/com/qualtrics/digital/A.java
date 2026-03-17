package com.qualtrics.digital;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
class A {
    private final ConcurrentMap a = new ConcurrentHashMap();

    enum a {
        INITIALIZE_PROJECT
    }

    A() {
    }

    void a(a aVar) {
        if (b(aVar)) {
            return;
        }
        this.a.put(aVar, new CountDownLatch(1));
    }

    boolean b(a aVar) {
        return this.a.containsKey(aVar);
    }

    void c(a aVar) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a.get(aVar);
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.a.remove(aVar);
        }
    }

    boolean a(a aVar, int i) {
        String string;
        CountDownLatch countDownLatch = (CountDownLatch) this.a.get(aVar);
        if (countDownLatch == null) {
            return true;
        }
        if (i < 0) {
            i = 0;
        }
        try {
            if (countDownLatch.await(i, TimeUnit.SECONDS)) {
                string = null;
            } else {
                StringBuilder sb = new StringBuilder("Operation timed out after ");
                sb.append(i);
                sb.append(" seconds for operation: ");
                sb.append(aVar);
                string = sb.toString();
            }
        } catch (InterruptedException unused) {
            StringBuilder sb2 = new StringBuilder("Waiting for operation was interrupted for operation: ");
            sb2.append(aVar);
            string = sb2.toString();
        } catch (Exception unused2) {
            StringBuilder sb3 = new StringBuilder("An unexpected error occurred while waiting for operation: ");
            sb3.append(aVar);
            string = sb3.toString();
        }
        if (string == null) {
            return true;
        }
        B.a(string);
        return false;
    }
}
