import { Card, CardContent, CardFooter, CardHeader } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import { Avatar, AvatarFallback, AvatarImage } from '@/components/ui/avatar';
import { Clock, Users, Star, BookOpen } from 'lucide-react';
import { useCardHover } from '@/components/animations/GSAPAnimations';
import { motion } from 'framer-motion';

export interface Course {
  id: string;
  title: string;
  description: string;
  instructor: {
    name: string;
    avatar: string;
  };
  thumbnail: string;
  duration: string;
  students: number;
  rating: number;
  price?: number;
  category: string;
  level: 'Beginner' | 'Intermediate' | 'Advanced';
  isEnrolled?: boolean;
}

interface CourseCardProps {
  course: Course;
  onEnroll?: (courseId: string) => void;
}

export const CourseCard: React.FC<CourseCardProps> = ({ course, onEnroll }) => {
  const cardRef = useCardHover();

  const getLevelColor = (level: string) => {
    switch (level) {
      case 'Beginner':
        return 'bg-success/10 text-success hover:bg-success/20';
      case 'Intermediate':
        return 'bg-warning/10 text-warning hover:bg-warning/20';
      case 'Advanced':
        return 'bg-destructive/10 text-destructive hover:bg-destructive/20';
      default:
        return 'bg-secondary';
    }
  };

  return (
    <motion.div
      ref={cardRef}
      className="course-card"
      whileHover={{ scale: 1.02 }}
      transition={{ type: "spring", stiffness: 300, damping: 30 }}
    >
      <Card className="overflow-hidden h-full bg-card border-border shadow-card">
        {/* Course Thumbnail */}
        <div className="relative aspect-video overflow-hidden">
          <img
            src={course.thumbnail}
            alt={course.title}
            className="w-full h-full object-cover transition-transform duration-300 hover:scale-105"
          />
          <div className="absolute top-3 right-3">
            <Badge className={getLevelColor(course.level)}>
              {course.level}
            </Badge>
          </div>
          {course.isEnrolled && (
            <div className="absolute top-3 left-3">
              <Badge className="bg-success text-success-foreground">
                Enrolled
              </Badge>
            </div>
          )}
        </div>

        <CardHeader className="p-4">
          <div className="flex items-start justify-between gap-2">
            <div className="flex-1">
              <Badge variant="secondary" className="mb-2 text-xs">
                {course.category}
              </Badge>
              <h3 className="font-semibold text-lg leading-tight line-clamp-2">
                {course.title}
              </h3>
            </div>
            {course.price && (
              <div className="text-right">
                <span className="text-xl font-bold text-primary">
                  ${course.price}
                </span>
              </div>
            )}
          </div>
        </CardHeader>

        <CardContent className="px-4 pb-2">
          <p className="text-sm text-muted-foreground line-clamp-2 mb-4">
            {course.description}
          </p>

          {/* Instructor */}
          <div className="flex items-center gap-2 mb-4">
            <Avatar className="h-8 w-8">
              <AvatarImage src={course.instructor.avatar} />
              <AvatarFallback>
                {course.instructor.name.split(' ').map(n => n[0]).join('')}
              </AvatarFallback>
            </Avatar>
            <span className="text-sm text-muted-foreground">
              {course.instructor.name}
            </span>
          </div>

          {/* Course Stats */}
          <div className="flex items-center gap-4 text-xs text-muted-foreground">
            <div className="flex items-center gap-1">
              <Clock className="h-3 w-3" />
              <span>{course.duration}</span>
            </div>
            <div className="flex items-center gap-1">
              <Users className="h-3 w-3" />
              <span>{course.students.toLocaleString()}</span>
            </div>
            <div className="flex items-center gap-1">
              <Star className="h-3 w-3 fill-warning text-warning" />
              <span>{course.rating}</span>
            </div>
          </div>
        </CardContent>

        <CardFooter className="p-4 pt-0">
          <Button
            className="w-full"
            variant={course.isEnrolled ? "secondary" : "default"}
            onClick={() => onEnroll?.(course.id)}
          >
            <BookOpen className="w-4 h-4 mr-2" />
            {course.isEnrolled ? "Continue Learning" : "Enroll Now"}
          </Button>
        </CardFooter>
      </Card>
    </motion.div>
  );
};