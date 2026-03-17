package io.ktor.http.parsing;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/http/parsing/ComplexGrammar;", "", "", "Lio/ktor/http/parsing/Grammar;", "getGrammars", "()Ljava/util/List;", "grammars"}, k = 1, mv = {1, 4, 1})
public interface ComplexGrammar {
    List<Grammar> getGrammars();
}
