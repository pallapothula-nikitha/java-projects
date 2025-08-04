package files;
import java.io.IOException;
import java.nio.*;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.*;
public class FileHandling {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		Path  path = Paths.get("data.txt");
		List<String> l = Files.readAllLines(path);
		System.out.println(l);
		
		Path p =Paths.get("write.txt");
		Files.write(p, List.of("Bujd","Fsfs"));
		List<String> lw = Files.readAllLines(p);
		System.out.println(lw);
		
		Path source = Paths.get("a.txt");
		Path destination = Paths.get("b.txt");

		Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
		System.out.println("File copied successfully.");
		
		WatchService watcher = FileSystems.getDefault().newWatchService();
		Path dir = Paths.get("mydir");
		dir.register(watcher, StandardWatchEventKinds.ENTRY_CREATE);
		WatchKey k = watcher.take();
		for(WatchEvent<?> eve:k.pollEvents()) {
			System.out.println("New file: "+ eve.context());
		}

	}

}
