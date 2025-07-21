package main.utility;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.*;

import main.datastructures.SimConfig;
import main.objects.*;

import org.yaml.snakeyaml.error.YAMLException;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.*;

public class YamlSimConfig {
	
	public static SimConfig readConfig(String filePath) {
		LoaderOptions options = new LoaderOptions();
		
		Constructor constructor = new Constructor(options) {
			{
	            yamlConstructors.put(Tag.MAP, new SetSimConfig());
			}
			
			class SetSimConfig extends AbstractConstruct {

				@Override
				public Object construct(Node node) {
	                if (!(node instanceof MappingNode)) {
	                    throw new YAMLException("Expected a mapping node");
	                }
	                
	                MappingNode mappingNode = (MappingNode) node;
	                Map<String, Node> simConfMap = new HashMap<String, Node>();
	                
	                for (NodeTuple tuple : mappingNode.getValue()) {
	                    String key = ((ScalarNode) tuple.getKeyNode()).getValue();
	                    simConfMap.put(key, tuple.getValueNode());
	                }
	                
	                double timeStep = parseDouble(simConfMap.get("timeStep"));
	            	int gWidth = parseInt(simConfMap.get("width"));
	            	int gHeight = parseInt(simConfMap.get("height"));
	            	int dT = parseInt(simConfMap.get("dT"));
	            	int ref = parseInt(simConfMap.get("ref"));
	                
					return new SimConfig(timeStep, gWidth, gHeight, dT, ref);
				}
				
				private int parseInt(Node node) {
					return Integer.parseInt(((ScalarNode) node).getValue());
				}
				
	            private double parseDouble(Node node) {
	                return Double.parseDouble(((ScalarNode) node).getValue());
	            }
				
			}
		};

	    try (InputStream input = new FileInputStream(filePath)) {
	        Yaml yaml = new Yaml(constructor);
	        Iterable<Object> rawObjects = yaml.loadAll(input);
	        
	        Iterator<Object> itr = rawObjects.iterator();
	        
	        if(!itr.hasNext()) {
	        	throw new RuntimeException("SimConfig is empty or incomplete. Please fix configuration file.");
	        }
	        
	        SimConfig output = (SimConfig) itr.next();
	        
	        return output;

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to load SimConfig: " + e.getMessage(), e);
	    }
		
	}
	
}
