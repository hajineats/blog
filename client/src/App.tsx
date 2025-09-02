import { useState, useMemo } from 'react';
import { BlogCard } from '@/components/BlogCard';
import { BlogPost } from '@/components/BlogPost';
import { BlogHeader } from '@/components/BlogHeader';
import type {BlogPost as BlogPostType} from '@/types/blog';

// Sample blog data
const samplePosts: BlogPostType[] = [
  {
    id: 1,
    title: "Getting Started with React and TypeScript",
    excerpt: "Learn how to set up a modern React application with TypeScript, including best practices and common patterns.",
    content: `React and TypeScript make a powerful combination for building robust web applications. TypeScript adds static type checking to JavaScript, which helps catch errors early and provides better developer experience with intelligent code completion and refactoring tools.

In this post, we'll explore how to set up a React project with TypeScript from scratch, configure the development environment, and implement some common patterns that will make your code more maintainable and scalable.

First, let's start by creating a new React project with TypeScript support. The easiest way is to use Create React App with the TypeScript template, but we can also use Vite for a faster development experience.

TypeScript interfaces are particularly useful in React for defining component props and state. They provide compile-time type checking and excellent IntelliSense support in modern editors.

When working with React hooks, TypeScript can infer most types automatically, but sometimes you'll need to provide explicit type annotations, especially when working with complex state objects or when the initial state is null or undefined.`,
    author: "John Doe",
    publishedAt: "2024-01-15",
    tags: ["React", "TypeScript", "Web Development"],
    slug: "getting-started-react-typescript"
  },
  {
    id: 2,
    title: "Building Modern UIs with Tailwind CSS",
    excerpt: "Discover how Tailwind CSS can speed up your development workflow and help you create beautiful, responsive designs.",
    content: `Tailwind CSS is a utility-first CSS framework that provides low-level utility classes to build custom designs directly in your markup. Unlike traditional CSS frameworks that provide pre-designed components, Tailwind gives you the building blocks to create your own unique designs.

The utility-first approach might seem verbose at first, but it offers several advantages: you have complete control over your design, you don't have to fight against framework defaults, and you can create consistent designs using a predefined design system.

Tailwind's responsive design features make it easy to create layouts that work across all device sizes. The framework uses a mobile-first approach, where you design for mobile devices first and then add larger screen styles as needed.

The framework also includes a powerful configuration system that allows you to customize colors, spacing, typography, and other design tokens to match your brand and design requirements.

One of the best features of Tailwind is its purge functionality, which removes unused CSS from your final bundle, resulting in very small CSS files in production.`,
    author: "Jane Smith",
    publishedAt: "2024-01-10",
    tags: ["CSS", "Tailwind", "Design", "Frontend"],
    slug: "building-modern-uis-tailwind"
  },
  {
    id: 3,
    title: "State Management in React: A Complete Guide",
    excerpt: "Explore different state management solutions for React applications, from useState to Redux and beyond.",
    content: `State management is one of the most important aspects of building React applications. As your application grows, managing state becomes increasingly complex, and choosing the right state management solution can make a significant difference in your development experience and application performance.

React provides several built-in hooks for managing state, including useState for local component state and useContext for sharing state across components. For many applications, these built-in solutions are sufficient.

However, as applications grow larger and more complex, you might need more sophisticated state management solutions. Redux has been the go-to choice for many developers, providing a predictable state container with powerful debugging tools.

More recently, newer solutions like Zustand and Jotai have gained popularity for their simplicity and smaller bundle sizes. These libraries provide similar functionality to Redux but with less boilerplate code.

The key is to choose the right tool for your specific use case. Start simple with React's built-in state management, and only add complexity when you actually need it.`,
    author: "Mike Johnson",
    publishedAt: "2024-01-05",
    tags: ["React", "State Management", "Redux", "JavaScript"],
    slug: "state-management-react-guide"
  },
  {
    id: 4,
    title: "The Future of Web Development",
    excerpt: "Exploring emerging trends and technologies that will shape the future of web development.",
    content: `Web development is constantly evolving, with new technologies and frameworks emerging regularly. As we look toward the future, several trends are shaping how we build web applications.

Server-side rendering (SSR) and static site generation (SSG) are becoming increasingly important for performance and SEO. Frameworks like Next.js, Nuxt.js, and SvelteKit are leading this trend by providing excellent developer experience while delivering fast, SEO-friendly applications.

WebAssembly (WASM) is opening up new possibilities for web applications by allowing developers to run code written in languages like Rust, C++, and Go directly in the browser with near-native performance.

The rise of edge computing is changing how we think about deploying and scaling web applications. Edge functions allow us to run server-side code closer to users, reducing latency and improving user experience.

Progressive Web Apps (PWAs) continue to blur the line between web and native applications, providing app-like experiences while maintaining the reach and accessibility of the web.

As these technologies mature, we can expect to see more powerful, performant, and user-friendly web applications that rival native applications in functionality and user experience.`,
    author: "Sarah Wilson",
    publishedAt: "2024-01-01",
    tags: ["Web Development", "Future", "Technology", "Trends"],
    slug: "future-web-development"
  }
];

function App() {
  const [selectedPost, setSelectedPost] = useState<BlogPostType | null>(null);
  const [searchQuery, setSearchQuery] = useState('');

  const filteredPosts = useMemo(() => {
    if (!searchQuery) return samplePosts;
    
    return samplePosts.filter(post =>
      post.title.toLowerCase().includes(searchQuery.toLowerCase()) ||
      post.excerpt.toLowerCase().includes(searchQuery.toLowerCase()) ||
      post.tags.some(tag => tag.toLowerCase().includes(searchQuery.toLowerCase()))
    );
  }, [searchQuery]);

  const handleReadMore = (post: BlogPostType) => {
    setSelectedPost(post);
  };

  const handleBack = () => {
    setSelectedPost(null);
  };

  const handleSearch = (query: string) => {
    setSearchQuery(query);
  };

  if (selectedPost) {
    return <BlogPost post={selectedPost} onBack={handleBack} />;
  }

  return (
    <div className="min-h-screen bg-background">
      <BlogHeader onSearch={handleSearch} />
      <main className="container mx-auto px-4 py-8">
        {filteredPosts.length === 0 ? (
          <div className="text-center py-12">
            <p className="text-muted-foreground">No posts found matching your search.</p>
          </div>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {filteredPosts.map((post) => (
              <BlogCard
                key={post.id}
                post={post}
                onReadMore={handleReadMore}
              />
            ))}
          </div>
        )}
      </main>
      
      <footer className="border-t mt-16 py-8">
        <div className="container mx-auto px-4 text-center text-muted-foreground">
          <p>&copy; 2024 Modern Blog. Built with React, Vite, and shadcn/ui.</p>
        </div>
      </footer>
    </div>
  );
}

export default App;