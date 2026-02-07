package keyboard.data;

public interface DataSourceMethods<R> {
	public R fetchData();
	public void processData();
	public void saveDataToDisk();
}