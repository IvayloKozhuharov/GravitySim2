package main.utility;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.*;

import main.objects.*;

import org.yaml.snakeyaml.error.YAMLException;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.*;

public class YamlGSObjectInterpreter {

	public static List<GSObject> readObjects(String filePath) {
	    LoaderOptions options = new LoaderOptions();

	    Constructor constructor = new Constructor(options) {
	        {
	            yamlConstructors.put(Tag.MAP, new ConstructGSObject());
	        }

	        class ConstructGSObject extends AbstractConstruct {
	            @Override
	            public Object construct(Node node) {
	                if (!(node instanceof MappingNode)) {
	                    throw new YAMLException("Expected a mapping node");
	                }

	                MappingNode mappingNode = (MappingNode) node;
	                Map<String, Node> fieldMap = new HashMap<String, Node>();

	                for (NodeTuple tuple : mappingNode.getValue()) {
	                    String key = ((ScalarNode) tuple.getKeyNode()).getValue();
	                    fieldMap.put(key, tuple.getValueNode());
	                }

	                String type = ((ScalarNode) fieldMap.get("type")).getValue();
	                double mass = parseDouble(fieldMap.get("mass"));
	                double radius = parseDouble(fieldMap.get("radius"));
	                double[] pos = parseDoubleArray((SequenceNode) fieldMap.get("pos"));
	                double[] vel = parseDoubleArray((SequenceNode) fieldMap.get("vel"));
	                
	                switch (type) {
	                	case "SimpleObject":
		                    return new SimpleObject(mass, radius, pos, vel);
	                	default:
		                    throw new YAMLException("Unknown type: " + type);
	                }
	            }

	            private double parseDouble(Node node) {
	                return Double.parseDouble(((ScalarNode) node).getValue());
	            }

	            private double[] parseDoubleArray(SequenceNode node) {
	                List<Node> nodes = node.getValue();
	                double[] result = new double[nodes.size()];
	                for (int i = 0; i < nodes.size(); i++) {
	                    result[i] = Double.parseDouble(((ScalarNode) nodes.get(i)).getValue());
	                }
	                return result;
	            }
	        }
	    };

	    try (InputStream input = new FileInputStream(filePath)) {
	        Yaml yaml = new Yaml(constructor);
	        Iterable<Object> rawObjects = yaml.loadAll(input);

	        List<GSObject> result = new ArrayList<GSObject>();
	        for (Object obj : rawObjects) {
	            if (obj instanceof List) {
	                List<?> list = (List<?>) obj;
	                for (Object item : list) {
	                    result.add((GSObject) item);
	                }
	            } else {
	                result.add((GSObject) obj);
	            }
	        }

	        return result;

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to load GSObjects: " + e.getMessage(), e);
	    }
	}
}