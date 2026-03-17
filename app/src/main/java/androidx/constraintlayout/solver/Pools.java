package androidx.constraintlayout.solver;

/* JADX INFO: loaded from: classes2.dex */
final class Pools {

    interface Pool<T> {
        void IsEnabledMessage(T[] tArr, int i);

        T IsEnabledMessageCompanion();

        boolean IsEnabledMessageCompanion(T t);
    }

    private Pools() {
    }

    static class SimplePool<T> implements Pool<T> {
        private final Object[] FlutterError = new Object[256];
        private int IsEnabledMessageCompanion;

        SimplePool() {
        }

        @Override // androidx.constraintlayout.solver.Pools.Pool
        public final T IsEnabledMessageCompanion() {
            int i = this.IsEnabledMessageCompanion;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.FlutterError;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.IsEnabledMessageCompanion = i2;
            return t;
        }

        @Override // androidx.constraintlayout.solver.Pools.Pool
        public final boolean IsEnabledMessageCompanion(T t) {
            int i = this.IsEnabledMessageCompanion;
            Object[] objArr = this.FlutterError;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.IsEnabledMessageCompanion = i + 1;
            return true;
        }

        @Override // androidx.constraintlayout.solver.Pools.Pool
        public final void IsEnabledMessage(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.IsEnabledMessageCompanion;
                Object[] objArr = this.FlutterError;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.IsEnabledMessageCompanion = i3 + 1;
                }
            }
        }
    }
}
