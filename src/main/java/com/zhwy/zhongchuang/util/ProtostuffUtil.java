package com.zhwy.zhongchuang.util;

import com.dyuproject.protostuff.LinkedBuffer;
import com.dyuproject.protostuff.ProtostuffIOUtil;
import com.dyuproject.protostuff.Schema;
import com.dyuproject.protostuff.runtime.RuntimeSchema;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ProtostuffUtil {

	private static Map<Class<?>, Schema<?>> cachedSchema = new ConcurrentHashMap<Class<?>, Schema<?>>();
	// private static Objenesis objenesis = new ObjenesisStd(true);


	private static <T> Schema<T> getSchema(Class<T> clazz) {
		@SuppressWarnings("unchecked")
		Schema<T> schema = (Schema<T>) cachedSchema.get(clazz);
		if (schema == null) {
			schema = RuntimeSchema.getSchema(clazz);
			if (schema != null) {
				cachedSchema.put(clazz, schema);
			}
		}
		return schema;
	}

	/**
	 * 序列化
	 *
	 * @param obj
	 * @returnm
	 */
	public static <T> byte[] serializer(T obj) {
		@SuppressWarnings("unchecked")
		Class<T> clazz = (Class<T>) obj.getClass();
		LinkedBuffer buffer = LinkedBuffer.allocate(LinkedBuffer.DEFAULT_BUFFER_SIZE);
		try {
			Schema<T> schema = getSchema(clazz);
			return ProtostuffIOUtil.toByteArray(obj, schema, buffer);
		} catch (Exception e) {
			throw new IllegalStateException(e.getMessage(), e);
		} finally {
			buffer.clear();
		}
	}

	/**
	 * 反序列化
	 *
	 * @param data
	 * @param clazz
	 * @return
	 */
	public static <T> T deserializer(byte[] data, Class<T> clazz) {
		try {
			System.getProperties().setProperty("protostuff.runtime.always_use_sun_reflection_factory", "true");
			T obj = clazz.newInstance();
			Schema<T> schema = getSchema(clazz);
			ProtostuffIOUtil.mergeFrom(data, obj, schema);
			return obj;
		} catch (Exception e) {
			System.out.println("deserializer:" + e.getMessage());
			throw new IllegalStateException(e.getMessage(), e);
		}
	}

//	public static void main(String[] args) {
//		RetGridArray2D d2 = new RetGridArray2D();
//		d2.setEndLat(0);
//		d2.setStartLat(-60);
//
//		byte[] bb = serializer(d2);
//
//		d2 = new RetGridArray2D();
//		d2.setStartLat(-90);
//		RetGridArray2D d3 = null;
//		d3 = (RetGridArray2D) deserializer(bb, RetGridArray2D.class);
//		d3.toString();
//
//	}

}