package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import io.grpc.InternalServiceProviders;
import io.grpc.NameResolver;
import io.grpc.NameResolverProvider;
import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public final class DnsNameResolverProvider extends NameResolverProvider {
    @Override // io.grpc.NameResolverProvider
    public final boolean FlutterError() {
        return true;
    }

    @Override // io.grpc.NameResolverProvider
    public final int IsEnabledMessageCompanion() {
        return 5;
    }

    @Override // io.grpc.NameResolver.Factory
    public final /* synthetic */ NameResolver ColorUtilsCompanion(URI uri, NameResolver.Args args) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String str = (String) Preconditions.checkNotNull(uri.getPath(), "targetPath");
        Preconditions.checkArgument(str.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", str, uri);
        String strSubstring = str.substring(1);
        uri.getAuthority();
        return new DnsNameResolver(strSubstring, args, GrpcUtil.ArtificialStackFrames, Stopwatch.createUnstarted(), InternalServiceProviders.IsEnabledMessage(getClass().getClassLoader()));
    }

    @Override // io.grpc.NameResolver.Factory
    public final String ColorUtils() {
        return "dns";
    }
}
