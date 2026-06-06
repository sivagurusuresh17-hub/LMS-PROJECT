import { Button } from '@/components/ui/button';
import { Card, CardContent } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import { CourseCard } from '@/components/course/CourseCard';
import { featuredCourses, mockStats } from '@/data/mockData';
import { useHeroAnimation, useCardRevealAnimation, useStatsAnimation } from '@/components/animations/GSAPAnimations';
import { motion } from 'framer-motion';
import { 
  BookOpen, 
  Users, 
  Award, 
  Target, 
  ArrowRight,
  Play,
  CheckCircle,
  Star
} from 'lucide-react';
import { useNavigate } from 'react-router-dom';

const LandingPage = () => {
  const navigate = useNavigate();
  const heroRef = useHeroAnimation();
  const coursesRef = useCardRevealAnimation();
  const statsRef = useStatsAnimation();

  const getStatIcon = (iconName: string) => {
    switch (iconName) {
      case 'users': return Users;
      case 'book': return BookOpen;
      case 'award': return Award;
      case 'target': return Target;
      default: return BookOpen;
    }
  };

  const features = [
    {
      icon: BookOpen,
      title: 'Expert-Created Content',
      description: 'Learn from industry professionals with real-world experience'
    },
    {
      icon: Users,
      title: 'Community Learning',
      description: 'Join thousands of students in interactive discussions'
    },
    {
      icon: Award,
      title: 'Certificates',
      description: 'Earn recognized certificates upon course completion'
    }
  ];

  return (
    <div className="min-h-screen">
      {/* Hero Section */}
      <section ref={heroRef} className="relative min-h-[90vh] flex items-center justify-center overflow-hidden">
        <div className="hero-bg absolute inset-0 bg-gradient-hero opacity-90"></div>
        <div className="hero-bg absolute inset-0 bg-[url('https://images.unsplash.com/photo-1522202176988-66273c2fd55f?w=1920&h=1080&fit=crop')] bg-cover bg-center opacity-20"></div>
        
        <div className="relative z-10 text-center text-white px-4 max-w-4xl mx-auto">
          <motion.div
            initial={{ opacity: 0, y: 30 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.8 }}
          >
            <Badge className="hero-title mb-6 bg-white/10 text-white border-white/20 hover:bg-white/20">
              🚀 New courses every week
            </Badge>
          </motion.div>
          
          <h1 className="hero-title text-5xl md:text-7xl font-bold mb-6 leading-tight">
            Learn Without
            <span className="block bg-white text-transparent bg-clip-text">
              Limits
            </span>
          </h1>
          
          <p className="hero-subtitle text-xl md:text-2xl mb-8 text-white/90 max-w-2xl mx-auto">
            Master new skills with our comprehensive online courses taught by industry experts
          </p>
          
          <div className="hero-cta flex flex-col sm:flex-row gap-4 justify-center items-center">
            <Button size="lg" className="btn-hero text-lg px-8 py-6">
              <Play className="w-5 h-5 mr-2" />
              Start Learning Today
            </Button>
            <Button size="lg" variant="outline" className="btn-hero border-2 text-lg px-8 py-6">
              View Courses
              <ArrowRight className="w-5 h-5 ml-2" />
            </Button>
          </div>
        </div>
      </section>

      {/* Stats Section */}
      <section ref={statsRef} className="py-20 bg-secondary/30">
        <div className="max-w-6xl mx-auto px-4">
          <div className="grid grid-cols-2 md:grid-cols-4 gap-6">
            {mockStats.map((stat, index) => {
              const IconComponent = getStatIcon(stat.icon);
              return (
                <motion.div
                  key={index}
                  className="stat-card"
                  whileHover={{ scale: 1.05 }}
                  transition={{ type: "spring", stiffness: 300 }}
                >
                  <Card className="text-center p-6 bg-card/50 backdrop-blur-sm border-border/50">
                    <CardContent className="p-0">
                      <div className="w-12 h-12 bg-primary/10 rounded-full flex items-center justify-center mx-auto mb-4">
                        <IconComponent className="w-6 h-6 text-primary" />
                      </div>
                      <div className="text-3xl font-bold text-foreground mb-2">
                        {stat.value}
                      </div>
                      <div className="text-sm font-medium text-foreground mb-1">
                        {stat.label}
                      </div>
                      <div className="text-xs text-muted-foreground">
                        {stat.description}
                      </div>
                    </CardContent>
                  </Card>
                </motion.div>
              );
            })}
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-20">
        <div className="max-w-6xl mx-auto px-4">
          <div className="text-center mb-16">
            <h2 className="text-4xl font-bold mb-4">Why Choose EduFlow?</h2>
            <p className="text-xl text-muted-foreground max-w-2xl mx-auto">
              Experience learning like never before with our innovative platform
            </p>
          </div>
          
          <div className="grid md:grid-cols-3 gap-8">
            {features.map((feature, index) => (
              <motion.div
                key={index}
                initial={{ opacity: 0, y: 30 }}
                whileInView={{ opacity: 1, y: 0 }}
                transition={{ duration: 0.6, delay: index * 0.1 }}
                viewport={{ once: true }}
              >
                <Card className="text-center p-8 h-full card-hover">
                  <CardContent className="p-0">
                    <div className="w-16 h-16 bg-primary/10 rounded-full flex items-center justify-center mx-auto mb-6">
                      <feature.icon className="w-8 h-8 text-primary" />
                    </div>
                    <h3 className="text-xl font-semibold mb-4">{feature.title}</h3>
                    <p className="text-muted-foreground">{feature.description}</p>
                  </CardContent>
                </Card>
              </motion.div>
            ))}
          </div>
        </div>
      </section>

      {/* Featured Courses */}
      <section ref={coursesRef} className="py-20 bg-secondary/30">
        <div className="max-w-6xl mx-auto px-4">
          <div className="text-center mb-16">
            <h2 className="text-4xl font-bold mb-4">Featured Courses</h2>
            <p className="text-xl text-muted-foreground max-w-2xl mx-auto">
              Start your learning journey with our most popular courses
            </p>
          </div>
          
          <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-8 mb-12">
            {featuredCourses.map((course) => (
              <CourseCard 
                key={course.id} 
                course={course}
                onEnroll={() => navigate('/signup')}
              />
            ))}
          </div>
          
          <div className="text-center">
            <Button 
              size="lg" 
              onClick={() => navigate('/courses')}
              className="px-8"
            >
              View All Courses
              <ArrowRight className="w-5 h-5 ml-2" />
            </Button>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-20 bg-gradient-primary text-white">
        <div className="max-w-4xl mx-auto text-center px-4">
          <h2 className="text-4xl font-bold mb-6">Ready to Transform Your Career?</h2>
          <p className="text-xl mb-8 text-white/90">
            Join thousands of students who have already started their learning journey
          </p>
          
          <div className="flex items-center justify-center gap-6 mb-8">
            <div className="flex items-center gap-2">
              <CheckCircle className="w-5 h-5" />
              <span>Lifetime Access</span>
            </div>
            <div className="flex items-center gap-2">
              <Star className="w-5 h-5 fill-current" />
              <span>4.8/5 Rating</span>
            </div>
            <div className="flex items-center gap-2">
              <Award className="w-5 h-5" />
              <span>Certificate Included</span>
            </div>
          </div>
          
          <Button 
            size="lg" 
            className="btn-hero text-lg px-8 py-6"
            onClick={() => navigate('/signup')}
          >
            Get Started Free
            <ArrowRight className="w-5 h-5 ml-2" />
          </Button>
        </div>
      </section>
    </div>
  );
};

export default LandingPage;