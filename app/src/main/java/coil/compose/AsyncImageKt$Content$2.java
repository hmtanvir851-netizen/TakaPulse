package coil.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: AsyncImage.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class AsyncImageKt$Content$2 implements MeasurePolicy {
    public static final AsyncImageKt$Content$2 INSTANCE = new AsyncImageKt$Content$2();

    AsyncImageKt$Content$2() {
    }

    /* renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m19measure3p2s80s(MeasureScope $this$Layout, List<? extends Measurable> list, long constraints) {
        return MeasureScope.layout$default($this$Layout, Constraints.getMinWidth-impl(constraints), Constraints.getMinHeight-impl(constraints), (Map) null, new Function1() { // from class: coil.compose.AsyncImageKt$Content$2$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 4, (Object) null);
    }
}
