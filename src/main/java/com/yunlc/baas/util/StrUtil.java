package com.yunlc.baas.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class StrUtil {

	private static final String NUMBER = "123456789";
	private static final String ALPHA_NUMBER = "abcdefg123hijklmn456opqrst789uvwxyz0";

	public static boolean isEmpty(String str) {
		return str == null || str.length() == 0;
	}

	public static boolean isNotEmpty(String str) {
		return str != null && str.length() > 0;
	}

	public static String getRandomNumber(int len) {
		
		Random rnd = new Random();
		
		StringBuffer sb = new StringBuffer();
		for (int i=0; i<len; i++) {
			sb.append(NUMBER.charAt(rnd.nextInt(NUMBER.length())));
		}
		
		return sb.toString();
	}
	
	public static String getRandomString(int len) {
		
		Random rnd = new Random();
		
		StringBuffer sb = new StringBuffer();
		for (int i=0; i<len; i++) {
			sb.append(ALPHA_NUMBER.charAt(rnd.nextInt(ALPHA_NUMBER.length())));
		}
		
		return sb.toString();
	}

	public static List<String> formatTags(String tags) {
		List<String> list = new ArrayList<>();
		
		if (!isEmpty(tags)) {
			String[] tagArr = tags.split(",|;");
			for (int i=0; i<tagArr.length; i++) {
				String tag = tagArr[i].trim();
				if (!isEmpty(tag)) {
					list.add(tag);
				}
			}
		}
		
		return list;
	}

	public static String json(List<String> list, String sep) {
		if (list == null || list.size() == 0) {
			return "";
		}
		
		int i=0;
		StringBuffer sb = new StringBuffer();
		for (String name : list) {
			if (i>0) {
				sb.append(sep);
			}
			sb.append(name);
			++i;
		}
		
		return sb.toString();
	}
}
