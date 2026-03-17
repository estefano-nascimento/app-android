package br.com.xpinc.acquisition.commons.test;

import androidx.arch.core.executor.testing.InstantTaskExecutorRule;
import io.reactivex.schedulers.TestScheduler;
import kotlin.Metadata;
import org.junit.Rule;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbr/com/xpinc/acquisition/commons/test/BaseVMTest;", "", "<init>", "()V", "instantExecutorRule", "Landroidx/arch/core/executor/testing/InstantTaskExecutorRule;", "scheduler", "Lio/reactivex/schedulers/TestScheduler;", "getScheduler", "()Lio/reactivex/schedulers/TestScheduler;", "commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@RunWith(MockitoJUnitRunner.Silent.class)
public class BaseVMTest {

    @Rule
    public InstantTaskExecutorRule ColorUtils = new InstantTaskExecutorRule();
    private final TestScheduler FlutterError = new TestScheduler();
}
