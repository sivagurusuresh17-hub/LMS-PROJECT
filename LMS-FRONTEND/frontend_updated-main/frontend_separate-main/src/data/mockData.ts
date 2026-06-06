import { Course } from '@/components/course/CourseCard';

export const mockCourses: Course[] = [
  {
    id: '1',
    title: 'Complete React Development Course',
    description: 'Master React from basics to advanced concepts including hooks, context, and state management with real-world projects.',
    instructor: {
      name: 'Dr. Sarah Wilson',
      avatar: 'https://images.unsplash.com/photo-1494790108755-2616b612b1a0?w=100&h=100&fit=crop&crop=faces'
    },
    thumbnail: 'https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=400&h=225&fit=crop',
    duration: '40 hours',
    students: 15420,
    rating: 4.8,
    price: 89,
    category: 'Programming',
    level: 'Intermediate'
  },
  {
    id: '2',
    title: 'Advanced GSAP Animations',
    description: 'Learn to create stunning web animations using GSAP. From basic tweens to complex timelines and scroll-triggered animations.',
    instructor: {
      name: 'Alex Rodriguez',
      avatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=100&h=100&fit=crop&crop=faces'
    },
    thumbnail: 'https://images.unsplash.com/photo-1558618047-3c8c76ca7d13?w=400&h=225&fit=crop',
    duration: '25 hours',
    students: 8950,
    rating: 4.9,
    price: 129,
    category: 'Animation',
    level: 'Advanced'
  },
  {
    id: '3',
    title: 'UI/UX Design Fundamentals',
    description: 'Complete guide to user interface and user experience design principles, tools, and best practices for modern applications.',
    instructor: {
      name: 'Emily Chen',
      avatar: 'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=100&h=100&fit=crop&crop=faces'
    },
    thumbnail: 'https://images.unsplash.com/photo-1561070791-2526d30994b5?w=400&h=225&fit=crop',
    duration: '30 hours',
    students: 12340,
    rating: 4.7,
    price: 99,
    category: 'Design',
    level: 'Beginner'
  },
  {
    id: '4',
    title: 'Node.js Backend Development',
    description: 'Build scalable backend applications with Node.js, Express, MongoDB, and implement RESTful APIs with authentication.',
    instructor: {
      name: 'Michael Torres',
      avatar: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=100&h=100&fit=crop&crop=faces'
    },
    thumbnail: 'https://images.unsplash.com/photo-1627398242454-45a1465c2479?w=400&h=225&fit=crop',
    duration: '35 hours',
    students: 9876,
    rating: 4.6,
    price: 119,
    category: 'Backend',
    level: 'Intermediate'
  },
  {
    id: '5',
    title: 'Machine Learning with Python',
    description: 'Comprehensive introduction to machine learning algorithms, data preprocessing, and model deployment using Python.',
    instructor: {
      name: 'Dr. Rajesh Kumar',
      avatar: 'https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100&h=100&fit=crop&crop=faces'
    },
    thumbnail: 'https://images.unsplash.com/photo-1555949963-aa79dcee981c?w=400&h=225&fit=crop',
    duration: '50 hours',
    students: 18765,
    rating: 4.9,
    price: 149,
    category: 'Data Science',
    level: 'Advanced'
  },
  {
    id: '6',
    title: 'Mobile App Development with Flutter',
    description: 'Create beautiful, cross-platform mobile applications using Flutter and Dart programming language.',
    instructor: {
      name: 'Lisa Anderson',
      avatar: 'https://images.unsplash.com/photo-1580489944761-15a19d654956?w=100&h=100&fit=crop&crop=faces'
    },
    thumbnail: 'https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?w=400&h=225&fit=crop',
    duration: '45 hours',
    students: 11230,
    rating: 4.8,
    price: 139,
    category: 'Mobile',
    level: 'Intermediate'
  }
];

export const featuredCourses = mockCourses.slice(0, 3);

export const mockStats = [
  {
    label: 'Students Enrolled',
    value: '50,000+',
    description: 'Active learners worldwide',
    icon: 'users'
  },
  {
    label: 'Courses Available',
    value: '250+',
    description: 'Expert-created content',
    icon: 'book'
  },
  {
    label: 'Expert Instructors',
    value: '100+',
    description: 'Industry professionals',
    icon: 'award'
  },
  {
    label: 'Success Rate',
    value: '95%',
    description: 'Course completion',
    icon: 'target'
  }
];