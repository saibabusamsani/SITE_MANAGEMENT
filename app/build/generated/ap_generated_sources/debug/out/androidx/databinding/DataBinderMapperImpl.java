package androidx.databinding;

public class DataBinderMapperImpl extends MergedDataBinderMapper {
  DataBinderMapperImpl() {
    addMapper(new com.leadwinner.gpms_upsida.DataBinderMapperImpl());
  }
}
