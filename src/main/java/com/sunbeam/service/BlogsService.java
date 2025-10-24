package com.sunbeam.service;

import com.sunbeam.entity.Blogs;

public interface BlogsService {

	Blogs createblog(Blogs blog);

	Blogs updateblog(int id, Blogs blog);

	void deleteblog(int id);

	Object getBlogByUser(int id);

	Object searchblogs(String keyword);

}
