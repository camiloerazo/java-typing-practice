package keyboard.data;

// R is the fetched data type
// T is the actual data type which were gonna work with
public abstract class AbstractDataSource<R, T> {

	protected R fetchedData;
	protected T data;
	protected String diskPathForSaving;

	protected abstract R fetchData();

	protected abstract T processData();

	protected abstract void saveDataToDisk();

	public void init() {
		fetchedData = fetchData();
		data = processData();
	}
}