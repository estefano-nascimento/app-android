package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.Pools;

/* JADX INFO: loaded from: classes2.dex */
public class Cache {
    Pools.Pool<ArrayRow> ColorUtilsCompanion = new Pools.SimplePool();
    Pools.Pool<ArrayRow> IsEnabledMessageCompanion = new Pools.SimplePool();
    Pools.Pool<SolverVariable> FlutterError = new Pools.SimplePool();
    SolverVariable[] ColorUtils = new SolverVariable[32];
}
