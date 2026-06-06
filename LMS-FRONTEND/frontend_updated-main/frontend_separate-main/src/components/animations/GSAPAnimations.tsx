import { useEffect, useRef } from 'react';
import { gsap } from 'gsap';
import { ScrollTrigger } from 'gsap/ScrollTrigger';

// Register GSAP plugins
if (typeof window !== 'undefined') {
  gsap.registerPlugin(ScrollTrigger);
}

export const useHeroAnimation = () => {
  const ref = useRef<HTMLElement>(null);

  useEffect(() => {
    if (!ref.current) return;
    
    const ctx = gsap.context(() => {
      // Animate hero elements with stagger
      gsap.from(".hero-title", { 
        y: 60, 
        opacity: 0, 
        stagger: 0.15, 
        duration: 0.8,
        ease: "power3.out"
      });
      
      gsap.from(".hero-subtitle", { 
        y: 40, 
        opacity: 0, 
        duration: 0.7, 
        delay: 0.3,
        ease: "power3.out"
      });
      
      gsap.from(".hero-cta", { 
        scale: 0.9, 
        opacity: 0, 
        duration: 0.6, 
        delay: 0.5,
        ease: "back.out(1.7)"
      });

      // Background animation
      gsap.to(".hero-bg", {
        scale: 1.1,
        duration: 20,
        ease: "none",
        repeat: -1,
        yoyo: true
      });
    }, ref);

    return () => ctx.revert();
  }, []);

  return ref;
};

export const useCardRevealAnimation = () => {
  const ref = useRef<HTMLElement>(null);

  useEffect(() => {
    if (!ref.current) return;

    const ctx = gsap.context(() => {
      gsap.from(".course-card", {
        y: 50,
        opacity: 0,
        stagger: 0.1,
        duration: 0.6,
        ease: "power2.out",
        scrollTrigger: {
          trigger: ref.current,
          start: "top 80%",
          toggleActions: "play none none reverse"
        }
      });
    }, ref);

    return () => ctx.revert();
  }, []);

  return ref;
};

export const useStatsAnimation = () => {
  const ref = useRef<HTMLElement>(null);

  useEffect(() => {
    if (!ref.current) return;

    const ctx = gsap.context(() => {
      gsap.from(".stat-card", {
        scale: 0.8,
        opacity: 0,
        stagger: 0.2,
        duration: 0.7,
        ease: "back.out(1.7)",
        scrollTrigger: {
          trigger: ref.current,
          start: "top 70%",
          toggleActions: "play none none reverse"
        }
      });
    }, ref);

    return () => ctx.revert();
  }, []);

  return ref;
};

// Card hover animation hook
export const useCardHover = () => {
  const ref = useRef<HTMLDivElement>(null);

  useEffect(() => {
    if (!ref.current) return;

    const element = ref.current;
    
    const handleMouseEnter = () => {
      gsap.to(element, {
        y: -8,
        scale: 1.02,
        duration: 0.3,
        ease: "power2.out",
        boxShadow: "0 20px 40px -10px rgba(59, 130, 246, 0.15)"
      });
    };

    const handleMouseLeave = () => {
      gsap.to(element, {
        y: 0,
        scale: 1,
        duration: 0.3,
        ease: "power2.out",
        boxShadow: "0 4px 6px -1px rgba(0, 0, 0, 0.1)"
      });
    };

    element.addEventListener('mouseenter', handleMouseEnter);
    element.addEventListener('mouseleave', handleMouseLeave);

    return () => {
      element.removeEventListener('mouseenter', handleMouseEnter);
      element.removeEventListener('mouseleave', handleMouseLeave);
    };
  }, []);

  return ref;
};